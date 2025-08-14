package design_patterns.factory;

/**
 * 枚举是工厂模式吗?
 *
 * @author qijunlin
 * @date 2022/3/16 4:17 PM 周三
 */
public enum ShapeEnum implements Shape {
    RECTANGLE("Rectangle") {
        @Override
        public void draw() {
            System.out.println("Inside Rectangle::draw() method.");
        }
    },
    SQUARE("Square") {
        @Override
        public void draw() {
            System.out.println("Inside Square::draw() method.");
        }
    },

    CIRCLE("Circle") {
        @Override
        public void draw() {
            System.out.println("Inside Circle::draw() method.");
        }
    };

    private String name;

    ShapeEnum(String name) {
    }


}
