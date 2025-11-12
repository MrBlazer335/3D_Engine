package org.example.engine;

import java.util.concurrent.Callable;

import static org.lwjgl.glfw.GLFW.*;
import static org.lwjgl.opengl.GL11C.GL_TRUE;


public class Window {
    private final long windowHandle;
    private int height;
    private int width;
    private Callable<Void> resizeFunc;

    public Window(String title, WindowOptions opts, Callable<Void> resizeFunc, long windowHandle) {
        this.windowHandle = windowHandle;
        this.resizeFunc = resizeFunc;
        if (!glfwInit()){
            throw new IllegalStateException("Unable to initialize GLFW");
        }
        glfwDefaultWindowHints();
        glfwWindowHint(GLFW_VISIBLE, GLFW_FALSE);
        glfwWindowHint(GLFW_RESIZABLE, GLFW_TRUE);
        glfwWindowHint(GLFW_CONTEXT_VERSION_MAJOR, 3);
        glfwWindowHint(GLFW_CONTEXT_VERSION_MINOR, 2);
        if (opts.height > 0 && opts.width > 0) {
            glfwWindowHint(GLFW_OPENGL_PROFILE, GLFW_OPENGL_COMPAT_PROFILE);
        }
        else {
            glfwWindowHint(GLFW_OPENGL_PROFILE, GLFW_OPENGL_CORE_PROFILE);
            glfwWindowHint(GLFW_OPENGL_FORWARD_COMPAT, GL_TRUE);
        }
    }


    public static class WindowOptions{
        public boolean compatibleProfile;
        public int fps;
        public int height;
        public int width;
        public int ups = Engine.TARGET_UPS;
    }
}
