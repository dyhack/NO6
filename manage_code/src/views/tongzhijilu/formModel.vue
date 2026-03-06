<template>
	<el-dialog :title="formTitle" v-model="formVisible" width="600px">
		<el-form :model="form" :rules="rules" ref="formRef" label-width="120px">
			<el-form-item label="预约编号" prop="yuyuebianhao">
				<el-input v-model="form.yuyuebianhao" placeholder="预约编号" :disabled="true"></el-input>
			</el-form-item>
			<el-form-item label="医生账号" prop="yishengzhanghao">
				<el-input v-model="form.yishengzhanghao" placeholder="医生账号" :disabled="true"></el-input>
			</el-form-item>
			<el-form-item label="用户账号" prop="zhanghao">
				<el-input v-model="form.zhanghao" placeholder="用户账号" :disabled="true"></el-input>
			</el-form-item>
			<el-form-item label="通知类型" prop="tongzhileixing">
				<el-select v-model="form.tongzhileixing" placeholder="通知类型" style="width: 100%" :disabled="type=='info'">
					<el-option label="预约成功通知" :value="1"></el-option>
					<el-option label="就诊前一天提醒" :value="2"></el-option>
					<el-option label="就诊前一小时提醒" :value="3"></el-option>
				</el-select>
			</el-form-item>
			<el-form-item label="通知内容" prop="tongzhineirong">
				<el-input v-model="form.tongzhineirong" type="textarea" :rows="3" placeholder="通知内容" :disabled="type=='info'"></el-input>
			</el-form-item>
			<el-form-item label="发送状态" prop="fasongzhuangtai">
				<el-select v-model="form.fasongzhuangtai" placeholder="发送状态" style="width: 100%" :disabled="type=='info'">
					<el-option label="待发送" :value="0"></el-option>
					<el-option label="发送成功" :value="1"></el-option>
					<el-option label="发送失败" :value="2"></el-option>
				</el-select>
			</el-form-item>
			<el-form-item label="重试次数" prop="chongshicishu">
				<el-input-number v-model="form.chongshicishu" :min="0" :disabled="type=='info'" style="width: 100%"></el-input-number>
			</el-form-item>
			<el-form-item label="失败原因" prop="shibaiyuanyin" v-if="form.fasongzhuangtai==2">
				<el-input v-model="form.shibaiyuanyin" type="textarea" :rows="2" placeholder="失败原因" :disabled="type=='info'"></el-input>
			</el-form-item>
			<el-form-item label="计划发送时间" prop="jihuafasongshijian">
				<el-date-picker v-model="form.jihuafasongshijian" type="datetime" placeholder="计划发送时间" style="width: 100%" :disabled="type=='info'" value-format="YYYY-MM-DD HH:mm:ss"></el-date-picker>
			</el-form-item>
			<el-form-item label="实际发送时间" prop="shijifasongshijian" v-if="form.fasongzhuangtai==1">
				<el-date-picker v-model="form.shijifasongshijian" type="datetime" placeholder="实际发送时间" style="width: 100%" :disabled="true" value-format="YYYY-MM-DD HH:mm:ss"></el-date-picker>
			</el-form-item>
			<el-form-item label="就诊时间" prop="jiuzhenshijian">
				<el-date-picker v-model="form.jiuzhenshijian" type="datetime" placeholder="就诊时间" style="width: 100%" :disabled="true" value-format="YYYY-MM-DD HH:mm:ss"></el-date-picker>
			</el-form-item>
		</el-form>
		<template #footer>
			<span class="dialog-footer">
				<el-button @click="formVisible = false">关闭</el-button>
				<el-button type="primary" @click="save" v-if="type!='info'">保存</el-button>
			</span>
		</template>
	</el-dialog>
</template>

<script setup>
import { ref, reactive, getCurrentInstance } from 'vue'
import { ElMessage } from 'element-plus'

const context = getCurrentInstance()?.appContext.config.globalProperties;
const formVisible = ref(false)
const formTitle = ref('')
const type = ref('')
const formRef = ref(null)

const form = reactive({
	id: null,
	yuyuebianhao: '',
	yishengzhanghao: '',
	zhanghao: '',
	tongzhileixing: 1,
	tongzhineirong: '',
	fasongzhuangtai: 0,
	chongshicishu: 0,
	shibaiyuanyin: '',
	jihuafasongshijian: '',
	shijifasongshijian: '',
	jiuzhenshijian: ''
})

const rules = {
	yuyuebianhao: [{ required: true, message: '请输入预约编号', trigger: 'blur' }],
	tongzhileixing: [{ required: true, message: '请选择通知类型', trigger: 'change' }],
	tongzhineirong: [{ required: true, message: '请输入通知内容', trigger: 'blur' }],
	fasongzhuangtai: [{ required: true, message: '请选择发送状态', trigger: 'change' }],
	jihuafasongshijian: [{ required: true, message: '请选择计划发送时间', trigger: 'change' }]
}

const init = (id = null, formType = 'add', row = null) => {
	type.value = formType
	if (formType == 'add') {
		formTitle.value = '新增通知记录'
		resetForm()
		formVisible.value = true
	} else if (formType == 'edit') {
		formTitle.value = '修改通知记录'
		getInfo(id)
	} else if (formType == 'info') {
		formTitle.value = '查看通知记录'
		getInfo(id)
	}
}

const resetForm = () => {
	form.id = null
	form.yuyuebianhao = ''
	form.yishengzhanghao = ''
	form.zhanghao = ''
	form.tongzhileixing = 1
	form.tongzhineirong = ''
	form.fasongzhuangtai = 0
	form.chongshicishu = 0
	form.shibaiyuanyin = ''
	form.jihuafasongshijian = ''
	form.shijifasongshijian = ''
	form.jiuzhenshijian = ''
}

const getInfo = (id) => {
	context.$http({
		url: `tongzhijilu/info/${id}`,
		method: 'get'
	}).then(res => {
		if (res.data.code == 0) {
			Object.assign(form, res.data.data)
			formVisible.value = true
		}
	})
}

const save = () => {
	formRef.value.validate((valid) => {
		if (valid) {
			let url = type.value == 'add' ? 'tongzhijilu/add' : 'tongzhijilu/update'
			let method = type.value == 'add' ? 'post' : 'post'
			context.$http({
				url: url,
				method: method,
				data: form
			}).then(res => {
				if (res.data.code == 0) {
					ElMessage.success(type.value == 'add' ? '新增成功' : '修改成功')
					formVisible.value = false
					emit('formModelChange')
				} else {
					ElMessage.error(res.data.msg || '操作失败')
				}
			})
		}
	})
}

const emit = defineEmits(['formModelChange'])

defineExpose({
	init
})
</script>

<style lang="scss" scoped>
.dialog-footer {
	display: flex;
	justify-content: flex-end;
	gap: 10px;
}
</style>
