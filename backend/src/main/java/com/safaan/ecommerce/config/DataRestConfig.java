package com.safaan.ecommerce.config;

import com.safaan.ecommerce.entity.Product;
import com.safaan.ecommerce.entity.ProductCategory;
import jakarta.persistence.EntityManager;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.rest.core.config.RepositoryRestConfiguration;
import org.springframework.data.rest.webmvc.config.RepositoryRestConfigurer;
import org.springframework.http.HttpMethod;
import org.springframework.web.servlet.config.annotation.CorsRegistry;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Configuration
public class DataRestConfig implements RepositoryRestConfigurer {

    private EntityManager entityManager;

    @Autowired
    public DataRestConfig(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

    @Override
    public void configureRepositoryRestConfiguration(RepositoryRestConfiguration config, CorsRegistry cors) {
        HttpMethod[] unsupportedMethods = {
                HttpMethod.DELETE,
                HttpMethod.POST,
                HttpMethod.PUT
        };

        config.getExposureConfiguration()
                .forDomainType(Product.class)
                .withItemExposure((metadata,httpsMethods) -> httpsMethods.disable(unsupportedMethods))
                .withCollectionExposure((metadata,httpsMethods) -> httpsMethods.disable(unsupportedMethods));

        config.getExposureConfiguration()
                .forDomainType(ProductCategory.class)
                .withItemExposure((metadata,httpsMethods) -> httpsMethods.disable(unsupportedMethods))
                .withCollectionExposure((metadata,httpsMethods) -> httpsMethods.disable(unsupportedMethods));


        exposeIds(config);
    }

    private void exposeIds(RepositoryRestConfiguration config) {
        List<Class<?>> entityClasses = entityManager.getMetamodel().getEntities().stream()
                .map(entityType -> entityType.getJavaType())
                .collect(Collectors.toList());

        Class<?>[] domainTypes = entityClasses.toArray(new Class[0]);
        config.exposeIdsFor(domainTypes);
    }
}
