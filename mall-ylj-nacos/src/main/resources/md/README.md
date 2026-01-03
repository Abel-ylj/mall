## 集成nacos

```xml
<parent>
  <groupId>org.springframework.boot</groupId>
  <artifactId>spring-boot-starter-parent</artifactId>
  <!-- 为了测试nacos 1.4.2       -->
  <version>2.3.2.RELEASE</version>
  <relativePath/> <!-- lookup parent from repository -->
</parent>

<properties>
  <!--  演示nacos组件使用  -->
  <spring-cloud.version>Hoxton.SR8</spring-cloud.version>
  <springboot.version>2.3.2.RELEASE</springboot.version>
  <springcloudalibaba.version>2.2.5.RELEASE</springcloudalibaba.version>
</properties>

<dependencyManagement>
  <dependencies>
    <dependency>
      <groupId>org.springframework.cloud</groupId>
      <artifactId>spring-cloud-dependencies</artifactId>
      <version>${spring-cloud.version}</version>
      <type>pom</type>
      <scope>import</scope>
    </dependency>

    <dependency>
      <groupId>org.springframework.boot</groupId>
      <artifactId>spring-boot-dependencies</artifactId>
      <version>${springboot.version}</version>
      <type>pom</type>
      <scope>import</scope>
    </dependency>

    <dependency>
      <groupId>com.alibaba.cloud</groupId>
      <artifactId>spring-cloud-alibaba-dependencies</artifactId>
      <version>${springcloudalibaba.version}</version>
      <type>pom</type>
      <scope>import</scope>
    </dependency>
  </dependencies>
</dependencyManagement>



<dependencies>
  <!-- 为了支持springmvc和tomcat  -->
  <dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-web</artifactId>
  </dependency>

  <dependency>
    <groupId>com.alibaba.cloud</groupId>
    <artifactId>spring-cloud-starter-alibaba-nacos-config</artifactId>
  </dependency>
</dependencies>
```

```java
bootstrap.yml -> nacos
```



## nacos数据模型

nacos数据模型 

* 命名空间-namespace 默认是public
* 分组-group 默认是DEFAULT_GROUP

<img src="/Users/yanglujian/projects/mall/mall-learning/mall-ylj-nacos/src/main/resources/md/README.assets/image-20260103145440389.png" alt="image-20260103145440389" style="zoom:50%;" />