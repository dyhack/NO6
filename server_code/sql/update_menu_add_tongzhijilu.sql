-- 更新管理员菜单，添加通知记录管理
-- 注意：这是管理员角色的菜单配置更新

-- 首先查看当前菜单配置
SELECT * FROM menu WHERE id = 1;

-- 备份原数据
CREATE TABLE IF NOT EXISTS menu_backup AS SELECT * FROM menu WHERE id = 1;

-- 更新管理员角色的菜单（id=1）
-- 在"就诊通知管理"之后添加"通知记录管理"菜单
UPDATE menu 
SET menujson = REPLACE(
    menujson,
    '{"child":[{"allButtons":["新增","查看","修改","删除","签到"],"appFrontIcon":"cuIcon-pic","buttons":["查看","修改","删除"],"classname":"jiuzhentongzhi","menu":"就诊通知","menuJump":"列表","tableName":"jiuzhentongzhi"}],"fontClass":"icon-common39","menu":"就诊通知管理","unicode":"&#xeeba;"}',
    '{"child":[{"allButtons":["新增","查看","修改","删除","签到"],"appFrontIcon":"cuIcon-pic","buttons":["查看","修改","删除"],"classname":"jiuzhentongzhi","menu":"就诊通知","menuJump":"列表","tableName":"jiuzhentongzhi"}],"fontClass":"icon-common39","menu":"就诊通知管理","unicode":"&#xeeba;"},{"child":[{"allButtons":["新增","查看","修改","删除","重试"],"appFrontIcon":"cuIcon-notice","buttons":["查看","修改","删除","重试"],"classname":"tongzhijilu","menu":"通知记录","menuJump":"列表","tableName":"tongzhijilu"}],"fontClass":"icon-common39","menu":"通知记录管理","unicode":"&#xeeba;"}'
)
WHERE id = 1;

-- 验证更新结果
SELECT menujson FROM menu WHERE id = 1;
