# 智能运营分析模块使用说明

## 模块概述
智能运营分析模块是ELADMIN后台管理系统的扩展模块，提供访问统计、交易统计、异常检测、策略效果预测和运营报告生成等功能，帮助运营人员快速了解业务情况并做出决策。

## 功能特性

### 1. 访问统计
- 按日期统计访问量
- 按页面统计访问量
- 统计总访问量

### 2. 交易统计
- 按日期统计交易额
- 按交易类型统计
- 统计总交易额和交易笔数
- 计算平均客单价

### 3. 异常检测
- 自动检测交易额异常波动
- 支持自定义异常检测规则
- 异常结果可视化展示

### 4. 策略效果预测
- 基于历史数据的线性预测
- 提供预测置信度
- 生成优化建议

### 5. 运营报告生成
- 自动生成运营报告
- 支持自定义报告类型
- 报告内容包含访问统计、交易统计和异常检测结果

## 技术实现

### 后端
- Spring Boot 2.7.18
- Spring Data JPA
- MySQL

### 前端
- Vue.js 2.x
- Element UI
- ECharts (用于数据可视化)

## 安装步骤

### 1. 数据库安装
执行 `sql/analytics.sql` 文件创建所需的数据库表：
```bash
mysql -u username -p database_name < sql/analytics.sql
```

### 2. 后端集成
模块已自动集成到ELADMIN系统中，无需额外配置。

### 3. 前端集成

#### 3.1 创建API文件
在 `src/api` 目录下创建 `analytics.js` 文件：
```javascript
import request from '@/utils/request'

export function getVisitStats(startDate, endDate) {
  return request({
    url: '/api/analytics/visit',
    method: 'get',
    params: { startDate, endDate }
  })
}

export function getTransactionStats(startDate, endDate) {
  return request({
    url: '/api/analytics/transaction',
    method: 'get',
    params: { startDate, endDate }
  })
}

export function detectAnomalies(startDate, endDate) {
  return request({
    url: '/api/analytics/anomalies',
    method: 'get',
    params: { startDate, endDate }
  })
}

export function generateReport(type, startDate, endDate) {
  return request({
    url: '/api/analytics/report',
    method: 'post',
    params: { type, startDate, endDate }
  })
}

export function predictStrategyEffect(params) {
  return request({
    url: '/api/analytics/predict',
    method: 'post',
    data: params
  })
}
```

#### 3.2 创建Vue组件
在 `src/views` 目录下创建 `analytics` 目录，并创建以下组件：

- `VisitStats.vue` - 访问统计页面
- `TransactionStats.vue` - 交易统计页面
- `AnomalyDetection.vue` - 异常检测页面
- `ReportGeneration.vue` - 报告生成页面
- `StrategyPrediction.vue` - 策略效果预测页面

#### 3.3 配置路由
在 `src/router/index.js` 中添加路由配置：
```javascript
{
  path: '/analytics',
  component: Layout,
  redirect: '/analytics/visit',
  name: 'Analytics',
  meta: { title: '智能运营分析', icon: 'chart' },
  children: [
    {
      path: 'visit',
      name: 'VisitStats',
      component: () => import('@/views/analytics/VisitStats'),
      meta: { title: '访问统计', icon: 'eye' }
    },
    {
      path: 'transaction',
      name: 'TransactionStats',
      component: () => import('@/views/analytics/TransactionStats'),
      meta: { title: '交易统计', icon: 'money' }
    },
    {
      path: 'anomalies',
      name: 'AnomalyDetection',
      component: () => import('@/views/analytics/AnomalyDetection'),
      meta: { title: '异常检测', icon: 'warning' }
    },
    {
      path: 'report',
      name: 'ReportGeneration',
      component: () => import('@/views/analytics/ReportGeneration'),
      meta: { title: '报告生成', icon: 'document' }
    },
    {
      path: 'predict',
      name: 'StrategyPrediction',
      component: () => import('@/views/analytics/StrategyPrediction'),
      meta: { title: '策略预测', icon: 'trend-charts' }
    }
  ]
}
```

#### 3.4 配置权限
在后端 `sys_menu` 表中添加菜单权限：
```sql
INSERT INTO `sys_menu` (`name`, `permission`, `type`, `path`, `component`, `icon`, `sort`, `create_by`, `update_by`, `create_time`, `update_time`, `enabled`, `pid`, `sub_count`, `del_flag`) VALUES
('智能运营分析', 'analytics:*', 1, '/analytics', 'Layout', 'chart', 10, 'admin', 'admin', NOW(), NOW(), 1, 0, 5, 0),
('访问统计', 'analytics:visit:*', 2, 'visit', 'analytics/VisitStats', 'eye', 1, 'admin', 'admin', NOW(), NOW(), 1, (SELECT id FROM sys_menu WHERE name='智能运营分析'), 0, 0),
('交易统计', 'analytics:transaction:*', 2, 'transaction', 'analytics/TransactionStats', 'money', 2, 'admin', 'admin', NOW(), NOW(), 1, (SELECT id FROM sys_menu WHERE name='智能运营分析'), 0, 0),
('异常检测', 'analytics:anomalies:*', 2, 'anomalies', 'analytics/AnomalyDetection', 'warning', 3, 'admin', 'admin', NOW(), NOW(), 1, (SELECT id FROM sys_menu WHERE name='智能运营分析'), 0, 0),
('报告生成', 'analytics:report:*', 2, 'report', 'analytics/ReportGeneration', 'document', 4, 'admin', 'admin', NOW(), NOW(), 1, (SELECT id FROM sys_menu WHERE name='智能运营分析'), 0, 0),
('策略预测', 'analytics:predict:*', 2, 'predict', 'analytics/StrategyPrediction', 'trend-charts', 5, 'admin', 'admin', NOW(), NOW(), 1, (SELECT id FROM sys_menu WHERE name='智能运营分析'), 0, 0);
```

## API接口文档

### 1. 访问统计
- GET `/api/analytics/visit` - 获取访问统计数据
  - 参数：startDate (ISO日期时间格式), endDate (ISO日期时间格式)
  - 返回：访问统计数据

### 2. 交易统计
- GET `/api/analytics/transaction` - 获取交易统计数据
  - 参数：startDate (ISO日期时间格式), endDate (ISO日期时间格式)
  - 返回：交易统计数据

### 3. 异常检测
- GET `/api/analytics/anomalies` - 检测异常数据
  - 参数：startDate (ISO日期时间格式), endDate (ISO日期时间格式)
  - 返回：异常检测结果

### 4. 报告生成
- POST `/api/analytics/report` - 生成运营报告
  - 参数：type (报告类型), startDate (ISO日期时间格式), endDate (ISO日期时间格式)
  - 返回：运营报告

### 5. 策略预测
- POST `/api/analytics/predict` - 预测策略效果
  - 参数：JSON格式的策略参数
  - 返回：预测结果

## 使用示例

### 1. 获取访问统计数据
```javascript
import { getVisitStats } from '@/api/analytics'

const startDate = '2023-01-01T00:00:00'
const endDate = '2023-01-31T23:59:59'

getVisitStats(startDate, endDate).then(response => {
  console.log(response.data)
})
```

### 2. 生成运营报告
```javascript
import { generateReport } from '@/api/analytics'

const type = 'daily'
const startDate = '2023-01-01T00:00:00'
const endDate = '2023-01-31T23:59:59'

generateReport(type, startDate, endDate).then(response => {
  console.log(response.data)
})
```

## 扩展建议

1. **数据可视化优化**：使用ECharts或Highcharts实现更丰富的数据可视化效果
2. **机器学习集成**：使用Python的scikit-learn或TensorFlow实现更复杂的预测模型
3. **实时数据分析**：集成Apache Flink或Spark实现实时数据分析
4. **多维度分析**：支持按用户、地区、设备等多维度分析数据
5. **告警功能**：当检测到异常时发送邮件或短信告警

## 注意事项

1. 确保数据库已正确执行SQL脚本
2. 前端需要安装ECharts依赖：`npm install echarts --save`
3. 所有API接口需要管理员权限才能访问
4. 建议使用Redis缓存统计数据以提高性能
