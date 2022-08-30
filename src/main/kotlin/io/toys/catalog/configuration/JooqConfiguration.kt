package io.toys.catalog.configuration

import org.jooq.impl.DefaultConfiguration
import org.jooq.impl.DefaultDSLContext
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration
import org.springframework.boot.autoconfigure.jooq.JooqProperties
import org.springframework.boot.context.properties.EnableConfigurationProperties
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.context.annotation.Import
import org.springframework.transaction.annotation.EnableTransactionManagement
import javax.sql.DataSource


@Configuration
@EnableTransactionManagement
@Import(
    DataSourceAutoConfiguration::class,
)
@EnableConfigurationProperties(
    JooqProperties::class
)
open class JooqConfiguration {

    @Bean("dslContext")
    open fun dslContext(
        dataSource: DataSource,
        jooqProperties: JooqProperties
    ) = DefaultDSLContext(
        DefaultConfiguration().apply {
            this.set(dataSource)
            this.set(jooqProperties.sqlDialect)
        }
    )
}