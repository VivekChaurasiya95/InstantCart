package com.newrelic.agent.android.sessionReplay.internal;

import android.graphics.Bitmap;
import android.os.Build;
import androidx.compose.ui.autofill.s;
import androidx.compose.ui.graphics.i;
import androidx.compose.ui.graphics.painter.a;
import androidx.compose.ui.graphics.painter.c;
import androidx.compose.ui.graphics.vector.k0;
import com.newrelic.agent.android.logging.AgentLog;
import com.newrelic.agent.android.logging.AgentLogManager;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.CardContainer;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import kotlin.Metadata;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u0004\u0018\u00010\u00042\u0006\u0010\t\u001a\u00020\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u0004\u0018\u00010\u00062\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0016\u001a\u00020\u0004¢\u0006\u0004\b\u0017\u0010\bJ\u0017\u0010\u0018\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0016\u001a\u00020\u0004¢\u0006\u0004\b\u0018\u0010\u0019R\u001c\u0010\u001c\u001a\n \u001b*\u0004\u0018\u00010\u001a0\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/newrelic/agent/android/sessionReplay/internal/ComposePainterReflectionUtils;", "", "<init>", "()V", "Landroidx/compose/ui/graphics/painter/c;", "painter", "Landroid/graphics/Bitmap;", "extractBitmapFromWrappedPainter", "(Landroidx/compose/ui/graphics/painter/c;)Landroid/graphics/Bitmap;", "modifier", "extractPainterFromModifier", "(Ljava/lang/Object;)Landroidx/compose/ui/graphics/painter/c;", "Landroidx/compose/ui/graphics/painter/a;", "bitmapPainter", "extractBitmapFromBitmapPainter", "(Landroidx/compose/ui/graphics/painter/a;)Landroid/graphics/Bitmap;", "Landroidx/compose/ui/graphics/vector/k0;", "vectorPainter", "extractCachedBitmapFromVectorPainter", "(Landroidx/compose/ui/graphics/vector/k0;)Landroid/graphics/Bitmap;", "extractRootGroupFromVectorPainter", "(Landroidx/compose/ui/graphics/vector/k0;)Ljava/lang/Object;", "asyncImagePainter", "extractBitmapFromAsyncImagePath", "getDelegatePainter", "(Landroidx/compose/ui/graphics/painter/c;)Landroidx/compose/ui/graphics/painter/c;", "Lcom/newrelic/agent/android/logging/AgentLog;", "kotlin.jvm.PlatformType", "log", "Lcom/newrelic/agent/android/logging/AgentLog;", "android-agent_release"}, k = 1, mv = {1, 7, 1}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ComposePainterReflectionUtils {

    @NotNull
    public static final ComposePainterReflectionUtils INSTANCE = new ComposePainterReflectionUtils();
    private static final AgentLog log = AgentLogManager.getAgentLog();
    public static final int $stable = 8;

    private ComposePainterReflectionUtils() {
    }

    private final Bitmap extractBitmapFromWrappedPainter(c painter) {
        Bitmap bitmapExtractBitmapFromWrappedPainter;
        try {
            Field[] declaredFields = painter.getClass().getDeclaredFields();
            declaredFields.getClass();
            for (Field field : declaredFields) {
                field.setAccessible(true);
                Object obj = field.get(painter);
                if (obj instanceof a) {
                    return extractBitmapFromBitmapPainter((a) obj);
                }
                if ((obj instanceof c) && obj != painter && (bitmapExtractBitmapFromWrappedPainter = extractBitmapFromWrappedPainter((c) obj)) != null) {
                    return bitmapExtractBitmapFromWrappedPainter;
                }
            }
            return null;
        } catch (Exception e2) {
            log.warn("Error extracting bitmap from wrapped painter: " + e2.getMessage());
            return null;
        }
    }

    public final Bitmap extractBitmapFromAsyncImagePath(@NotNull c asyncImagePainter) {
        asyncImagePainter.getClass();
        try {
            try {
                Field declaredField = asyncImagePainter.getClass().getDeclaredField("painter$delegate");
                declaredField.setAccessible(true);
                Object obj = declaredField.get(asyncImagePainter);
                if (obj == null) {
                    log.warn("painter$delegate field is null in AsyncImagePainter");
                    return null;
                }
                Object objInvoke = obj.getClass().getMethod("getValue", null).invoke(obj, null);
                if (objInvoke == null) {
                    log.warn("Inner painter is null in AsyncImagePainter (image may still be loading)");
                    return null;
                }
                if (objInvoke instanceof a) {
                    return extractBitmapFromBitmapPainter((a) objInvoke);
                }
                if (objInvoke instanceof c) {
                    try {
                        Field declaredField2 = objInvoke.getClass().getDeclaredField(CardContainer.SubTypes.SUBTYPE_MEDIA_IMAGE);
                        declaredField2.setAccessible(true);
                        Object obj2 = declaredField2.get(objInvoke);
                        if (obj2 instanceof i) {
                            log.debug("Successfully extracted ImageBitmap from AsyncImagePainter inner painter");
                            return s.a((i) obj2);
                        }
                    } catch (NoSuchFieldException unused) {
                    }
                    Bitmap bitmapExtractBitmapFromWrappedPainter = extractBitmapFromWrappedPainter((c) objInvoke);
                    if (bitmapExtractBitmapFromWrappedPainter != null) {
                        return bitmapExtractBitmapFromWrappedPainter;
                    }
                }
                log.warn("Inner painter type not supported: ".concat(objInvoke.getClass().getName()));
                return null;
            } catch (NoSuchFieldException e2) {
                log.warn("Field not found in AsyncImagePainter path: " + e2.getMessage());
            }
        } catch (IllegalAccessException e3) {
            log.warn("Cannot access field in AsyncImagePainter path: " + e3.getMessage());
        } catch (NoSuchMethodException e4) {
            log.warn("Method not found in AsyncImagePainter path: " + e4.getMessage());
        } catch (Exception e5) {
            log.error("Error extracting bitmap from AsyncImagePainter path", e5);
        }
    }

    public final Bitmap extractBitmapFromBitmapPainter(@NotNull a bitmapPainter) {
        bitmapPainter.getClass();
        try {
            Field declaredField = bitmapPainter.getClass().getDeclaredField(CardContainer.SubTypes.SUBTYPE_MEDIA_IMAGE);
            declaredField.setAccessible(true);
            Object obj = declaredField.get(bitmapPainter);
            i iVar = obj instanceof i ? (i) obj : null;
            if (iVar != null) {
                return s.a(iVar);
            }
            return null;
        } catch (Exception e2) {
            log.error("Error extracting bitmap from BitmapPainter", e2);
            return null;
        }
    }

    public final Bitmap extractCachedBitmapFromVectorPainter(@NotNull k0 vectorPainter) {
        vectorPainter.getClass();
        try {
            Field declaredField = vectorPainter.getClass().getDeclaredField("vector");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(vectorPainter);
            if (obj == null) {
                log.warn("Vector field is null in VectorPainter");
                return null;
            }
            Field declaredField2 = obj.getClass().getDeclaredField("cacheDrawScope");
            declaredField2.setAccessible(true);
            Object obj2 = declaredField2.get(obj);
            if (obj2 == null) {
                log.warn("cacheDrawScope field is null in vector");
                return null;
            }
            Field declaredField3 = obj2.getClass().getDeclaredField("mCachedImage");
            declaredField3.setAccessible(true);
            Object obj3 = declaredField3.get(obj2);
            if (obj3 == null) {
                log.warn("mCachedImage field is null in cacheDrawScope");
                return null;
            }
            Field declaredField4 = obj3.getClass().getDeclaredField("bitmap");
            declaredField4.setAccessible(true);
            Object obj4 = declaredField4.get(obj3);
            if (obj4 instanceof Bitmap) {
                log.debug("Successfully extracted cached bitmap from VectorPainter");
                return (Bitmap) obj4;
            }
            if (obj4 instanceof i) {
                log.debug("Successfully extracted cached ImageBitmap from VectorPainter");
                return s.a((i) obj4);
            }
            return null;
        } catch (IllegalAccessException e2) {
            log.warn("Cannot access field in VectorPainter structure: " + e2.getMessage());
        } catch (NoSuchFieldException e3) {
            log.warn("Field not found in VectorPainter structure: " + e3.getMessage());
        } catch (Exception e4) {
            log.error("Error extracting cached bitmap from VectorPainter", e4);
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x008a A[Catch: Exception -> 0x008d, TRY_LEAVE, TryCatch #1 {Exception -> 0x008d, blocks: (B:30:0x007f, B:32:0x008a), top: B:41:0x007f }] */
    /* JADX WARN: Code duplicated, block: B:55:0x008d A[SYNTHETIC] */
    public final c extractPainterFromModifier(@NotNull Object modifier) {
        Object objInvoke;
        modifier.getClass();
        try {
            String[] strArr = {"painter", "intrinsicPainter", "imagePainter"};
            for (int i2 = 0; i2 < 3; i2++) {
                try {
                    Field declaredField = modifier.getClass().getDeclaredField(strArr[i2]);
                    declaredField.setAccessible(true);
                    Object obj = declaredField.get(modifier);
                    if (obj instanceof c) {
                        return (c) obj;
                    }
                    continue;
                } catch (IllegalAccessException | NoSuchFieldException unused) {
                }
            }
            Method[] declaredMethods = modifier.getClass().getDeclaredMethods();
            declaredMethods.getClass();
            for (Method method : declaredMethods) {
                if (Build.VERSION.SDK_INT >= 26) {
                    String name = method.getName();
                    name.getClass();
                    if (StringsKt.K(name, "painter", true) && method.getParameterTypes().length == 0 && c.class.isAssignableFrom(method.getReturnType())) {
                        try {
                            method.setAccessible(true);
                            objInvoke = method.invoke(modifier, null);
                            if (objInvoke instanceof c) {
                                return (c) objInvoke;
                            }
                            continue;
                        } catch (Exception unused2) {
                            continue;
                        }
                    }
                } else {
                    String name2 = method.getName();
                    name2.getClass();
                    if (StringsKt.K(name2, "painter", true) && c.class.isAssignableFrom(method.getReturnType())) {
                        method.setAccessible(true);
                        objInvoke = method.invoke(modifier, null);
                        if (objInvoke instanceof c) {
                            return (c) objInvoke;
                        }
                        continue;
                    }
                }
            }
        } catch (Exception e2) {
            log.error("Error extracting painter using reflection", e2);
        }
        return null;
    }

    public final Object extractRootGroupFromVectorPainter(@NotNull k0 vectorPainter) {
        vectorPainter.getClass();
        try {
            Field declaredField = vectorPainter.getClass().getDeclaredField("rootGroup");
            declaredField.setAccessible(true);
            return declaredField.get(vectorPainter);
        } catch (Exception unused) {
            String[] strArr = {"group", "vectorGroup", "root"};
            for (int i2 = 0; i2 < 3; i2++) {
                try {
                    Field declaredField2 = vectorPainter.getClass().getDeclaredField(strArr[i2]);
                    declaredField2.setAccessible(true);
                    Object obj = declaredField2.get(vectorPainter);
                    if (obj != null) {
                        return obj;
                    }
                } catch (Exception unused2) {
                }
            }
            return null;
        }
    }

    public final c getDelegatePainter(@NotNull c asyncImagePainter) {
        asyncImagePainter.getClass();
        try {
            String[] strArr = {"delegate", "painter", "currentPainter", "wrappedPainter"};
            for (int i2 = 0; i2 < 4; i2++) {
                try {
                    Field declaredField = asyncImagePainter.getClass().getDeclaredField(strArr[i2]);
                    declaredField.setAccessible(true);
                    Object obj = declaredField.get(asyncImagePainter);
                    if (obj instanceof c) {
                        return (c) obj;
                    }
                    continue;
                } catch (IllegalAccessException | NoSuchFieldException unused) {
                }
            }
            return null;
        } catch (Exception e2) {
            log.error("Error getting delegate painter from AsyncImagePainter", e2);
            return null;
        }
    }
}
