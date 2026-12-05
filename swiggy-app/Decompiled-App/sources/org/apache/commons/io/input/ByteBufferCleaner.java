package org.apache.commons.io.input;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes8.dex */
final class ByteBufferCleaner {
    private static final Cleaner INSTANCE = getCleaner();

    public interface Cleaner {
        void clean(ByteBuffer byteBuffer) throws ReflectiveOperationException;
    }

    public static final class Java8Cleaner implements Cleaner {
        private final Method cleanMethod;
        private final Method cleanerMethod;

        private Java8Cleaner() throws SecurityException, ReflectiveOperationException {
            this.cleanMethod = Class.forName("sun.misc.Cleaner").getMethod("clean", null);
            this.cleanerMethod = Class.forName("sun.nio.ch.DirectBuffer").getMethod("cleaner", null);
        }

        @Override // org.apache.commons.io.input.ByteBufferCleaner.Cleaner
        public void clean(ByteBuffer byteBuffer) throws ReflectiveOperationException {
            Object objInvoke = this.cleanerMethod.invoke(byteBuffer, null);
            if (objInvoke != null) {
                this.cleanMethod.invoke(objInvoke, null);
            }
        }
    }

    public static final class Java9Cleaner implements Cleaner {
        private final Method invokeCleaner;
        private final Object theUnsafe;

        private Java9Cleaner() throws SecurityException, ReflectiveOperationException {
            Class<?> cls = Class.forName("sun.misc.Unsafe");
            Field declaredField = cls.getDeclaredField("theUnsafe");
            declaredField.setAccessible(true);
            this.theUnsafe = declaredField.get(null);
            this.invokeCleaner = cls.getMethod("invokeCleaner", ByteBuffer.class);
        }

        @Override // org.apache.commons.io.input.ByteBufferCleaner.Cleaner
        public void clean(ByteBuffer byteBuffer) throws ReflectiveOperationException {
            this.invokeCleaner.invoke(this.theUnsafe, byteBuffer);
        }
    }

    public static void clean(ByteBuffer byteBuffer) {
        try {
            INSTANCE.clean(byteBuffer);
        } catch (Exception e2) {
            kotlinx.io.a.l("Failed to clean direct buffer.", e2);
        }
    }

    private static Cleaner getCleaner() {
        try {
            return new Java8Cleaner();
        } catch (Exception e2) {
            try {
                return new Java9Cleaner();
            } catch (Exception unused) {
                kotlinx.io.a.l("Failed to initialize a Cleaner.", e2);
                return null;
            }
        }
    }

    public static boolean isSupported() {
        return INSTANCE != null;
    }
}
