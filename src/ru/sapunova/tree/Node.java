package ru.sapunova.tree;

public class Node {
    private Integer value; // значение узла
    private Node parent; // родитель
    private Node left; // левый потомок
    private Node right; // правый потомок

    // конструктор без аргументов
    public Node() {
        this.value = null;
        this.parent = null;
        this.left = null;
        this.right = null;
    }

    // геттеры
    public Integer getValue() {
        return value;
    }

    public Node getParent() {
        return parent;
    }

    public Node getLeft() {
        return left;
    }

    public Node getRight() {
        return right;
    }

    // сеттеры
    public void setValue(Integer value) {
        this.value = value;
    }

    public void setParent(Node parent) {
        this.parent = parent;
    }

    // добавление значения
    public void add(int newValue) {
        if (this.value == null) {
            this.value = newValue;
            return;
        }
        if (newValue > this.value) {
            if (right == null) {
                right = new Node();
                right.parent = this;
            }
            right.add(newValue);
        } else {
            if (left == null) {
                left = new Node();
                left.parent = this;
            }
            left.add(newValue);
        }
    }

    // проверка существования значения
    public boolean existing(int curValue) {
        if (value == null) {
            return false;
        }
        if (value == curValue) {
            return true;
        }
        if (curValue > value) {
            return right != null && right.existing(curValue);
        } else {
            return left != null && left.existing(curValue);
        }
    }

    // удаление значения
    public void delete(int curValue) {
        if (value == null) {
            return;
        }
        if (curValue > value) {
            if (right != null) {
                right.delete(curValue);
            }
        } else if (curValue < value) {
            if (left != null) {
                left.delete(curValue);
            }
        } else {
            // нет потомков
            if (left == null && right == null) {
                if (parent == null) {
                    value = null;
                } else if (parent.left == this) {
                    parent.left = null;
                } else {
                    parent.right = null;
                }
                // один потомок
            } else if (left == null || right == null) {
                Node child = (left != null) ? left : right;
                if (parent == null) {
                    value = child.value;
                    left = child.left;
                    right = child.right;
                    if (left != null) {
                        left.parent = this;
                    }
                    if (right != null) {
                        right.parent = this;
                    }
                } else {
                    child.parent = parent;
                    if (parent.left == this) {
                        parent.left = child;
                    } else {
                        parent.right = child;
                    }
                }
                // два потомка
            } else {
                Node minRight = right;
                while (minRight.left != null) {
                    minRight = minRight.left;
                }
                this.value = minRight.value;
                minRight.delete(minRight.value);
            }
        }
    }

    // левосторонний обход в глубину (ЛКП)
    @Override
    public String toString() {
        if (value == null) {
            return "";
        }
        String result = "";
        if (left != null) {
            String leftStr = left.toString();
            if (!leftStr.isEmpty()) {
                result += leftStr + " ";
            }
        }
        result += value;
        if (right != null) {
            String rightStr = right.toString();
            if (!rightStr.isEmpty()) {
                result += " " + rightStr;
            }
        }
        return result;
    }
}
