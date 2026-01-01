package com.airobot.common.datascope.annotation

/**
 * 数据权限过滤注解
 *
 * @author airobot
 */
@Target(AnnotationTarget.FUNCTION)
@Retention(AnnotationRetention.RUNTIME)
@MustBeDocumented
public annotation class DataScope(
  /**
   * department alias
   */
  val deptAlias: String = "",
  /**
   * user alias
   */
  val userAlias: String = "",
  /**
   * 权限字符(用于多个角色匹配符合要求的权限)默认根据权限注解 `@RequiresPermission` 获取，多个权限用逗号分隔.
   */
  val permission: String = "",
)
