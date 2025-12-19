# Compile vào thư mục out và chạy ứng dụng

tao thu muc out neu chua co
```bash
    mkdir out
```

```bash
javac -d out ./gui/*.java ./service/*.java ./service/impl/*.java ./entity/*.java ./dto/*.java
java -cp "out;lib/*" gui.MainApp
```
