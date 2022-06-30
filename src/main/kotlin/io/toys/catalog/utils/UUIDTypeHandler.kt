package io.toys.catalog.utils

import org.apache.ibatis.type.JdbcType
import org.apache.ibatis.type.MappedTypes
import org.apache.ibatis.type.TypeHandler
import java.sql.CallableStatement
import java.sql.PreparedStatement
import java.sql.ResultSet
import java.sql.SQLException
import java.sql.Types
import java.util.UUID

@MappedTypes(UUID::class)
class UUIDTypeHandler : TypeHandler<UUID?> {
    @Throws(SQLException::class)
    override fun setParameter(ps: PreparedStatement, i: Int, parameter: UUID?, jdbcType: JdbcType) {
        if (parameter == null) {
            ps.setObject(i, null, Types.OTHER)
        } else {
            ps.setObject(i, parameter.toString(), Types.OTHER)
        }
    }

    @Throws(SQLException::class)
    override fun getResult(rs: ResultSet, columnName: String): UUID? {
        return toUUID(rs.getString(columnName))
    }

    @Throws(SQLException::class)
    override fun getResult(rs: ResultSet, columnIndex: Int): UUID? {
        return toUUID(rs.getString(columnIndex))
    }

    @Throws(SQLException::class)
    override fun getResult(cs: CallableStatement, columnIndex: Int): UUID? {
        return toUUID(cs.getString(columnIndex))
    }

    companion object {
        //        private val LOG: Logger = LoggerFactory.getLogger(UuidTypeHandler::class.java)
        private fun toUUID(value: String?): UUID? {
            if (value.isNullOrEmpty().not()) {
                return UUID.fromString(value)
            }
            return null
        }
    }
}
