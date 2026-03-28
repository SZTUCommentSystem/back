<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="学生作业id" prop="homeworkStudentId">
        <el-input
          v-model="queryParams.homeworkStudentId"
          placeholder="请输入学生作业id"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="学生id" prop="studentId">
        <el-input
          v-model="queryParams.studentId"
          placeholder="请输入学生id"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="状态" prop="infoState">
        <el-input
          v-model="queryParams.infoState"
          placeholder="请输入状态"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="题目id" prop="topicId">
        <el-input
          v-model="queryParams.topicId"
          placeholder="请输入题目id"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="得分" prop="infoNum">
        <el-input
          v-model="queryParams.infoNum"
          placeholder="请输入得分"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="批改信息" prop="infoCorrect">
        <el-input
          v-model="queryParams.infoCorrect"
          placeholder="请输入批改信息"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button
          type="primary"
          plain
          icon="el-icon-plus"
          size="mini"
          @click="handleAdd"
          v-hasPermi="['function:topicstudent:add']"
        >新增</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="success"
          plain
          icon="el-icon-edit"
          size="mini"
          :disabled="single"
          @click="handleUpdate"
          v-hasPermi="['function:topicstudent:edit']"
        >修改</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="danger"
          plain
          icon="el-icon-delete"
          size="mini"
          :disabled="multiple"
          @click="handleDelete"
          v-hasPermi="['function:topicstudent:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['function:topicstudent:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="topicstudentList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="主键ID" align="center" prop="id" />
      <el-table-column label="学生作业id" align="center" prop="homeworkStudentId" />
      <el-table-column label="学生id" align="center" prop="studentId" />
      <el-table-column label="状态" align="center" prop="infoState" />
      <el-table-column label="题目id" align="center" prop="topicId" />
      <el-table-column label="回答信息" align="center" prop="answerInfo" />
      <el-table-column label="得分" align="center" prop="infoNum" />
      <el-table-column label="批改信息" align="center" prop="infoCorrect" />
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['function:topicstudent:edit']"
          >修改</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['function:topicstudent:remove']"
          >删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <pagination
      v-show="total>0"
      :total="total"
      :page.sync="queryParams.pageNum"
      :limit.sync="queryParams.pageSize"
      @pagination="getList"
    />

    <!-- 添加或修改学生作业题目对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="500px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="学生作业id" prop="homeworkStudentId">
          <el-input v-model="form.homeworkStudentId" placeholder="请输入学生作业id" />
        </el-form-item>
        <el-form-item label="学生id" prop="studentId">
          <el-input v-model="form.studentId" placeholder="请输入学生id" />
        </el-form-item>
        <el-form-item label="状态" prop="infoState">
          <el-input v-model="form.infoState" placeholder="请输入状态" />
        </el-form-item>
        <el-form-item label="题目id" prop="topicId">
          <el-input v-model="form.topicId" placeholder="请输入题目id" />
        </el-form-item>
        <el-form-item label="回答信息" prop="answerInfo">
          <el-input v-model="form.answerInfo" type="textarea" placeholder="请输入内容" />
        </el-form-item>
        <el-form-item label="回答图片" prop="topicUrls">
          <image-upload v-model="form.topicUrls"/>
        </el-form-item>
        <el-form-item label="得分" prop="infoNum">
          <el-input v-model="form.infoNum" placeholder="请输入得分" />
        </el-form-item>
        <el-form-item label="批改信息" prop="infoCorrect">
          <el-input v-model="form.infoCorrect" placeholder="请输入批改信息" />
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import { listTopicstudent, getTopicstudent, delTopicstudent, addTopicstudent, updateTopicstudent } from "@/api/function/topicstudent";

export default {
  name: "Topicstudent",
  data() {
    return {
      // 遮罩层
      loading: true,
      // 选中数组
      ids: [],
      // 非单个禁用
      single: true,
      // 非多个禁用
      multiple: true,
      // 显示搜索条件
      showSearch: true,
      // 总条数
      total: 0,
      // 学生作业题目表格数据
      topicstudentList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        homeworkStudentId: null,
        studentId: null,
        infoState: null,
        topicId: null,
        answerInfo: null,
        infoNum: null,
        infoCorrect: null
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
      }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    /** 查询学生作业题目列表 */
    getList() {
      this.loading = true;
      listTopicstudent(this.queryParams).then(response => {
        this.topicstudentList = response.rows;
        this.total = response.total;
        this.loading = false;
      });
    },
    // 取消按钮
    cancel() {
      this.open = false;
      this.reset();
    },
    // 表单重置
    reset() {
      this.form = {
        id: null,
        homeworkStudentId: null,
        studentId: null,
        infoState: null,
        topicId: null,
        answerInfo: null,
        infoNum: null,
        infoCorrect: null
      };
      this.resetForm("form");
    },
    /** 搜索按钮操作 */
    handleQuery() {
      this.queryParams.pageNum = 1;
      this.getList();
    },
    /** 重置按钮操作 */
    resetQuery() {
      this.resetForm("queryForm");
      this.handleQuery();
    },
    // 多选框选中数据
    handleSelectionChange(selection) {
      this.ids = selection.map(item => item.id)
      this.single = selection.length!==1
      this.multiple = !selection.length
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.reset();
      this.open = true;
      this.title = "添加学生作业题目";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getTopicstudent(id).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改学生作业题目";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updateTopicstudent(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addTopicstudent(this.form).then(response => {
              this.$modal.msgSuccess("新增成功");
              this.open = false;
              this.getList();
            });
          }
        }
      });
    },
    /** 删除按钮操作 */
    handleDelete(row) {
      const ids = row.id || this.ids;
      this.$modal.confirm('是否确认删除学生作业题目编号为"' + ids + '"的数据项？').then(function() {
        return delTopicstudent(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {});
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('function/topicstudent/export', {
        ...this.queryParams
      }, `topicstudent_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
