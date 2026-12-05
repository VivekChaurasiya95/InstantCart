package com.newrelic.agent.android.sessionReplay.internal;

import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.Spannable;
import android.widget.TextView;
import androidx.compose.ui.layout.t1;
import androidx.compose.ui.node.f0;
import androidx.compose.ui.q;
import androidx.compose.ui.semantics.t;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.logging.AgentLog;
import com.newrelic.agent.android.logging.AgentLogManager;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import defpackage.w;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes4.dex */
public class ReflectionUtils {
    private static final String TAG = "ReflectionUtils";
    private static final AgentLog log = AgentLogManager.getAgentLog();
    private static Class<?> rnBackgroundDrawableClass = null;
    private static Field rnBackgroundColorField = null;
    private static Class<?> rnCompositeBackgroundDrawableClass = null;
    private static Field rnCompositeBackgroundField = null;
    private static Class<?> rnCSSBackgroundDrawableClass = null;
    private static Field rnCSSBackgroundColorField = null;
    private static Class<?> rnReactViewBackgroundDrawableClass = null;
    private static Field rnReactViewBackgroundColorField = null;
    private static boolean rnReflectionInitialized = false;
    private static boolean rnReflectionFailed = false;

    public static Paint getFillPaint(GradientDrawable gradientDrawable) {
        if (gradientDrawable == null) {
            return null;
        }
        try {
            Field declaredField = GradientDrawable.class.getDeclaredField("mFillPaint");
            declaredField.setAccessible(true);
            return (Paint) declaredField.get(gradientDrawable);
        } catch (IllegalAccessException | NoSuchFieldException e2) {
            log.debug("ReflectionUtils: Failed to get fill paint from GradientDrawable: " + e2.getMessage());
            return null;
        }
    }

    public static f0 getLayoutNode(t tVar) {
        try {
            Field declaredField = t.class.getDeclaredField("c");
            declaredField.setAccessible(true);
            return (f0) declaredField.get(tVar);
        } catch (IllegalAccessException | NoSuchFieldException e2) {
            log.debug("ReflectionUtils: Failed to get LayoutNode from SemanticsNode: " + e2.getMessage());
            return null;
        }
    }

    public static float getPaddingBottom(q qVar) throws ClassNotFoundException {
        return getPaddingField(qVar, "bottom");
    }

    public static float getPaddingEnd(q qVar) throws ClassNotFoundException {
        return getPaddingField(qVar, "end");
    }

    private static float getPaddingField(q qVar, String str) throws ClassNotFoundException {
        try {
            Field declaredField = Class.forName("androidx.compose.foundation.layout.y1").getDeclaredField(str);
            declaredField.setAccessible(true);
            Object obj = declaredField.get(qVar);
            return obj != null ? ((Float) obj).floatValue() : b.DEFAULT_ASPECT_RATIO;
        } catch (ClassCastException e2) {
            AgentLog agentLog = log;
            StringBuilder sbV = w.v("ReflectionUtils: Failed to cast padding field '", str, "' to float: ");
            sbV.append(e2.getMessage());
            agentLog.debug(sbV.toString());
            return b.DEFAULT_ASPECT_RATIO;
        } catch (IllegalAccessException e3) {
            e = e3;
            AgentLog agentLog2 = log;
            StringBuilder sbV2 = w.v("ReflectionUtils: Failed to get padding field '", str, "' from PaddingElement: ");
            sbV2.append(e.getMessage());
            agentLog2.debug(sbV2.toString());
            return b.DEFAULT_ASPECT_RATIO;
        } catch (NoSuchFieldException e4) {
            e = e4;
            AgentLog agentLog3 = log;
            StringBuilder sbV3 = w.v("ReflectionUtils: Failed to get padding field '", str, "' from PaddingElement: ");
            sbV3.append(e.getMessage());
            agentLog3.debug(sbV3.toString());
            return b.DEFAULT_ASPECT_RATIO;
        }
    }

    public static float getPaddingStart(q qVar) throws ClassNotFoundException {
        return getPaddingField(qVar, "start");
    }

    public static float getPaddingTop(q qVar) throws ClassNotFoundException {
        return getPaddingField(qVar, ComposeSessionReplayConstants.CSS.TOP);
    }

    public static t1 getPlaceable(f0 f0Var) {
        try {
            Field declaredField = f0.class.getDeclaredField("J");
            declaredField.setAccessible(true);
            return (t1) declaredField.get(f0Var);
        } catch (IllegalAccessException | NoSuchFieldException e2) {
            log.debug("ReflectionUtils: Failed to get Placeable from LayoutNode: " + e2.getMessage());
            return null;
        }
    }

    public static Integer getReactNativeBackgroundColor(Drawable drawable) {
        Object obj;
        if (drawable == null) {
            return null;
        }
        initializeReactNativeReflection();
        if (!rnReflectionInitialized) {
            return null;
        }
        try {
            Class<?> cls = rnCompositeBackgroundDrawableClass;
            if (cls != null && rnCompositeBackgroundField != null && cls.isInstance(drawable) && (obj = rnCompositeBackgroundField.get(drawable)) != null) {
                return getReactNativeBackgroundColor((Drawable) obj);
            }
            Class<?> cls2 = rnCSSBackgroundDrawableClass;
            if (cls2 != null && rnCSSBackgroundColorField != null && cls2.isInstance(drawable)) {
                return Integer.valueOf(rnCSSBackgroundColorField.getInt(drawable));
            }
            Class<?> cls3 = rnReactViewBackgroundDrawableClass;
            if (cls3 != null && rnReactViewBackgroundColorField != null && cls3.isInstance(drawable)) {
                return Integer.valueOf(rnReactViewBackgroundColorField.getInt(drawable));
            }
            Class<?> cls4 = rnBackgroundDrawableClass;
            if (cls4 != null && rnBackgroundColorField != null && cls4.isInstance(drawable)) {
                return Integer.valueOf(rnBackgroundColorField.getInt(drawable));
            }
            return null;
        } catch (IllegalAccessException e2) {
            log.debug("ReflectionUtils: Failed to access React Native background color field: " + e2.getMessage());
        } catch (Exception e3) {
            log.error("ReflectionUtils: Unexpected error extracting React Native background color: " + e3.getMessage());
        }
    }

    public static Spannable getReactNativeSpannable(TextView textView) {
        if (textView == null) {
            return null;
        }
        try {
            try {
                Object objInvoke = textView.getClass().getMethod("getSpanned", null).invoke(textView, null);
                if (objInvoke instanceof Spannable) {
                    return (Spannable) objInvoke;
                }
            } catch (NoSuchMethodException unused) {
                log.debug("ReflectionUtils: getSpanned() method not found, trying field access");
            }
            Field declaredField = textView.getClass().getDeclaredField("mSpanned");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(textView);
            if (obj instanceof Spannable) {
                return (Spannable) obj;
            }
        } catch (IllegalAccessException e2) {
            log.debug("ReflectionUtils: Cannot access mSpanned field: " + e2.getMessage());
        } catch (NoSuchFieldException e3) {
            log.debug("ReflectionUtils: mSpanned field not found in TextView (not a ReactTextView): " + e3.getMessage());
        } catch (Exception e4) {
            log.error("ReflectionUtils: Unexpected error getting React Native Spannable: " + e4.getMessage());
        }
        return null;
    }

    public static Paint getStrokePaint(GradientDrawable gradientDrawable) {
        if (gradientDrawable == null) {
            return null;
        }
        try {
            Field declaredField = GradientDrawable.class.getDeclaredField("mStrokePaint");
            declaredField.setAccessible(true);
            return (Paint) declaredField.get(gradientDrawable);
        } catch (IllegalAccessException | NoSuchFieldException e2) {
            log.debug("ReflectionUtils: Failed to get stroke paint from GradientDrawable: " + e2.getMessage());
            return null;
        }
    }

    private static void initializeReactNativeReflection() {
        boolean z;
        if (rnReflectionInitialized || rnReflectionFailed) {
            return;
        }
        try {
            try {
                Class<?> cls = Class.forName("com.facebook.react.uimanager.drawable.CSSBackgroundDrawable");
                rnCSSBackgroundDrawableClass = cls;
                Field declaredField = cls.getDeclaredField("mColor");
                rnCSSBackgroundColorField = declaredField;
                declaredField.setAccessible(true);
                z = true;
            } catch (ClassNotFoundException unused) {
                log.debug("ReflectionUtils: CSSBackgroundDrawable not found (not a newer React Native app)");
                z = false;
            } catch (NoSuchFieldException e2) {
                log.warn("ReflectionUtils: CSSBackgroundDrawable found but mColor field missing: " + e2.getMessage());
                z = false;
            }
            try {
                Class<?> cls2 = Class.forName("com.facebook.react.views.view.ReactViewBackgroundDrawable");
                rnReactViewBackgroundDrawableClass = cls2;
                Field declaredField2 = cls2.getDeclaredField("mColor");
                rnReactViewBackgroundColorField = declaredField2;
                declaredField2.setAccessible(true);
                z = true;
            } catch (ClassNotFoundException unused2) {
                log.debug("ReflectionUtils: ReactViewBackgroundDrawable not found (not an older React Native app)");
            } catch (NoSuchFieldException e3) {
                log.warn("ReflectionUtils: ReactViewBackgroundDrawable found but mColor field missing: " + e3.getMessage());
            }
            try {
                Class<?> cls3 = Class.forName("com.facebook.react.uimanager.drawable.BackgroundDrawable");
                rnBackgroundDrawableClass = cls3;
                Field declaredField3 = cls3.getDeclaredField("backgroundColor");
                rnBackgroundColorField = declaredField3;
                declaredField3.setAccessible(true);
                z = true;
            } catch (ClassNotFoundException unused3) {
                log.debug("ReflectionUtils: BackgroundDrawable not found (not a middle-version React Native app)");
            } catch (NoSuchFieldException e4) {
                log.warn("ReflectionUtils: BackgroundDrawable found but backgroundColor field missing: " + e4.getMessage());
            }
            try {
                Class<?> cls4 = Class.forName("com.facebook.react.uimanager.drawable.CompositeBackgroundDrawable");
                rnCompositeBackgroundDrawableClass = cls4;
                Field declaredField4 = cls4.getDeclaredField(AnalyticsAttribute.BACKGROUND_ATTRIBUTE_NAME);
                rnCompositeBackgroundField = declaredField4;
                declaredField4.setAccessible(true);
            } catch (ClassNotFoundException unused4) {
                log.debug("ReflectionUtils: CompositeBackgroundDrawable not found (not used in this React Native version)");
            } catch (NoSuchFieldException e5) {
                log.warn("ReflectionUtils: CompositeBackgroundDrawable found but background field missing: " + e5.getMessage());
            }
            if (z) {
                rnReflectionInitialized = true;
                log.debug("ReflectionUtils: React Native reflection initialized successfully");
            } else {
                rnReflectionFailed = true;
                log.debug("ReflectionUtils: No React Native drawable classes found - not a React Native app");
            }
        } catch (Exception e6) {
            log.error("ReflectionUtils: Unexpected error during React Native reflection initialization: " + e6.getMessage());
            rnReflectionFailed = true;
        }
    }

    public static boolean isReactNativeBackgroundDrawable(Drawable drawable) {
        if (drawable == null) {
            return false;
        }
        initializeReactNativeReflection();
        if (!rnReflectionInitialized) {
            return false;
        }
        Class<?> cls = rnCompositeBackgroundDrawableClass;
        if (cls != null && cls.isInstance(drawable)) {
            return true;
        }
        Class<?> cls2 = rnCSSBackgroundDrawableClass;
        if (cls2 != null && cls2.isInstance(drawable)) {
            return true;
        }
        Class<?> cls3 = rnReactViewBackgroundDrawableClass;
        if (cls3 != null && cls3.isInstance(drawable)) {
            return true;
        }
        Class<?> cls4 = rnBackgroundDrawableClass;
        return cls4 != null && cls4.isInstance(drawable);
    }
}
