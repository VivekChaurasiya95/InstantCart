package com.facebook.appevents.codeless.internal;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.RatingBar;
import android.widget.Spinner;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.TimePicker;
import androidx.core.view.t;
import com.facebook.internal.x;
import com.facebook.k;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.agent.android.util.Streams;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f16011a = new e();
    public static WeakReference b = new WeakReference(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Method f16012c;

    public static final View a(View view) {
        if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(e.class)) {
            while (view != null) {
                try {
                    e eVar = f16011a;
                    boolean zEquals = false;
                    if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(eVar)) {
                        try {
                            zEquals = view.getClass().getName().equals("com.facebook.react.ReactRootView");
                        } catch (Throwable th) {
                            com.facebook.internal.instrument.crashshield.a.a(th, eVar);
                        }
                    }
                    if (!zEquals) {
                        Object parent = view.getParent();
                        if (!(parent instanceof View)) {
                            break;
                        }
                        view = (View) parent;
                    } else {
                        return view;
                    }
                } catch (Throwable th2) {
                    com.facebook.internal.instrument.crashshield.a.a(th2, e.class);
                }
            }
        }
        return null;
    }

    public static final ArrayList b(View view) {
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(e.class)) {
            return null;
        }
        try {
            ArrayList arrayList = new ArrayList();
            if (view instanceof ViewGroup) {
                int childCount = ((ViewGroup) view).getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    arrayList.add(((ViewGroup) view).getChildAt(i2));
                }
            }
            return arrayList;
        } catch (Throwable th) {
            com.facebook.internal.instrument.crashshield.a.a(th, e.class);
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0050 A[Catch: all -> 0x004e, TRY_LEAVE, TryCatch #3 {all -> 0x004e, blocks: (B:16:0x0027, B:19:0x0030, B:28:0x0047, B:33:0x0050, B:41:0x0062, B:39:0x005d, B:26:0x0041, B:23:0x003b), top: B:84:0x0027, outer: #2, inners: #4 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x0059  */
    /* JADX WARN: Code duplicated, block: B:41:0x0062 A[Catch: all -> 0x004e, TRY_LEAVE, TryCatch #3 {all -> 0x004e, blocks: (B:16:0x0027, B:19:0x0030, B:28:0x0047, B:33:0x0050, B:41:0x0062, B:39:0x005d, B:26:0x0041, B:23:0x003b), top: B:84:0x0027, outer: #2, inners: #4 }] */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public static final int c(View view) {
        Class<?> cls;
        Class cls2;
        Set set = com.facebook.internal.instrument.crashshield.a.f16296a;
        if (set.contains(e.class)) {
            return 0;
        }
        try {
            view.getClass();
            int i2 = view instanceof ImageView ? 2 : 0;
            if (view.isClickable()) {
                i2 |= 32;
            }
            boolean zContains = set.contains(e.class);
            e eVar = f16011a;
            if (!zContains) {
                try {
                    ViewParent parent = view.getParent();
                    if (!(parent instanceof AdapterView)) {
                        if (set.contains(eVar)) {
                            cls = null;
                            if (cls != null || !cls.isInstance(parent)) {
                                cls2 = com.facebook.internal.instrument.crashshield.a.f16296a.contains(eVar) ? null : t.class;
                                if (cls2 != null && cls2.isInstance(parent)) {
                                }
                            }
                        } else {
                            try {
                                cls = Class.forName("android.support.v4.view.NestedScrollingChild");
                            } catch (ClassNotFoundException unused) {
                                cls = null;
                            } catch (Throwable th) {
                                com.facebook.internal.instrument.crashshield.a.a(th, eVar);
                                cls = null;
                            }
                            if (cls != null) {
                                if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(eVar)) {
                                }
                                if (cls2 != null) {
                                }
                            } else {
                                if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(eVar)) {
                                }
                                if (cls2 != null) {
                                }
                            }
                        }
                    }
                    i2 |= 512;
                } catch (Throwable th2) {
                    com.facebook.internal.instrument.crashshield.a.a(th2, e.class);
                }
            }
            if (!(view instanceof TextView)) {
                if (!(view instanceof Spinner) && !(view instanceof DatePicker)) {
                    if (view instanceof RatingBar) {
                        return i2 | Streams.DEFAULT_BUFFER_SIZE;
                    }
                    if (view instanceof RadioGroup) {
                        return i2 | 16384;
                    }
                    return ((view instanceof ViewGroup) && eVar.m(view, (View) b.get())) ? i2 | 64 : i2;
                }
                return i2 | 4096;
            }
            int i3 = i2 | 1025;
            if (view instanceof Button) {
                i3 = i2 | 1029;
                if (view instanceof Switch) {
                    i3 = i2 | 9221;
                } else if (view instanceof CheckBox) {
                    i3 = 33797 | i2;
                }
            }
            int i4 = i3;
            return view instanceof EditText ? i4 | Barcode.FORMAT_PDF417 : i4;
        } catch (Throwable th3) {
            com.facebook.internal.instrument.crashshield.a.a(th3, e.class);
            return 0;
        }
    }

    public static final JSONObject d(View view) {
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(e.class)) {
            return null;
        }
        try {
            view.getClass();
            if (view.getClass().getName().equals("com.facebook.react.ReactRootView")) {
                b = new WeakReference(view);
            }
            JSONObject jSONObject = new JSONObject();
            try {
                n(view, jSONObject);
                JSONArray jSONArray = new JSONArray();
                ArrayList arrayListB = b(view);
                int size = arrayListB.size();
                for (int i2 = 0; i2 < size; i2++) {
                    jSONArray.put(d((View) arrayListB.get(i2)));
                }
                jSONObject.put("childviews", jSONArray);
                return jSONObject;
            } catch (JSONException e2) {
                LogInstrumentation.e("com.facebook.appevents.codeless.internal.e", "Failed to create JSONObject for view.", e2);
                return jSONObject;
            }
        } catch (Throwable th) {
            com.facebook.internal.instrument.crashshield.a.a(th, e.class);
            return null;
        }
    }

    public static final View.OnClickListener f(View view) {
        Field declaredField;
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(e.class)) {
            return null;
        }
        try {
            Field declaredField2 = Class.forName("android.view.View").getDeclaredField("mListenerInfo");
            if (declaredField2 != null) {
                declaredField2.setAccessible(true);
            }
            Object obj = declaredField2.get(view);
            if (obj == null || (declaredField = Class.forName("android.view.View$ListenerInfo").getDeclaredField("mOnClickListener")) == null) {
                return null;
            }
            declaredField.setAccessible(true);
            Object obj2 = declaredField.get(obj);
            obj2.getClass();
            return (View.OnClickListener) obj2;
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException unused) {
            return null;
        } catch (Throwable th) {
            com.facebook.internal.instrument.crashshield.a.a(th, e.class);
            return null;
        }
    }

    public static final View.OnTouchListener g(View view) {
        Field declaredField;
        try {
            if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(e.class)) {
                try {
                    Field declaredField2 = Class.forName("android.view.View").getDeclaredField("mListenerInfo");
                    if (declaredField2 != null) {
                        declaredField2.setAccessible(true);
                    }
                    Object obj = declaredField2.get(view);
                    if (obj != null && (declaredField = Class.forName("android.view.View$ListenerInfo").getDeclaredField("mOnTouchListener")) != null) {
                        declaredField.setAccessible(true);
                        Object obj2 = declaredField.get(obj);
                        obj2.getClass();
                        return (View.OnTouchListener) obj2;
                    }
                } catch (ClassNotFoundException unused) {
                    k kVar = k.f16347a;
                } catch (IllegalAccessException unused2) {
                    k kVar2 = k.f16347a;
                } catch (NoSuchFieldException unused3) {
                    k kVar3 = k.f16347a;
                }
            }
            return null;
        } catch (Throwable th) {
            com.facebook.internal.instrument.crashshield.a.a(th, e.class);
            return null;
        }
    }

    public static final String h(View view) {
        CharSequence hint;
        String string;
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(e.class)) {
            return null;
        }
        try {
            if (view instanceof EditText) {
                hint = ((EditText) view).getHint();
            } else {
                hint = view instanceof TextView ? ((TextView) view).getHint() : null;
            }
            return (hint == null || (string = hint.toString()) == null) ? "" : string;
        } catch (Throwable th) {
            com.facebook.internal.instrument.crashshield.a.a(th, e.class);
            return null;
        }
    }

    public static final ViewGroup i(View view) {
        if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(e.class)) {
            try {
                ViewParent parent = view.getParent();
                if (parent instanceof ViewGroup) {
                    return (ViewGroup) parent;
                }
            } catch (Throwable th) {
                com.facebook.internal.instrument.crashshield.a.a(th, e.class);
                return null;
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00f4 A[EDGE_INSN: B:42:0x00f4->B:43:0x00f5 BREAK  A[LOOP:0: B:32:0x00c8->B:38:0x00e2]] */
    public static final String j(View view) {
        CharSequence charSequenceValueOf;
        Object selectedItem;
        String string;
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(e.class)) {
            return null;
        }
        try {
            if (!(view instanceof TextView)) {
                if (!(view instanceof Spinner)) {
                    if (!(view instanceof DatePicker)) {
                        if (!(view instanceof TimePicker)) {
                            if (!(view instanceof RadioGroup)) {
                                if (!(view instanceof RatingBar)) {
                                    charSequenceValueOf = null;
                                    break;
                                }
                                charSequenceValueOf = String.valueOf(((RatingBar) view).getRating());
                            } else {
                                int checkedRadioButtonId = ((RadioGroup) view).getCheckedRadioButtonId();
                                int childCount = ((RadioGroup) view).getChildCount();
                                int i2 = 0;
                                while (true) {
                                    if (i2 >= childCount) {
                                        charSequenceValueOf = null;
                                        break;
                                    }
                                    View childAt = ((RadioGroup) view).getChildAt(i2);
                                    if (childAt.getId() == checkedRadioButtonId && (childAt instanceof RadioButton)) {
                                        charSequenceValueOf = ((RadioButton) childAt).getText();
                                        break;
                                    }
                                    i2++;
                                }
                            }
                        } else {
                            Integer currentHour = ((TimePicker) view).getCurrentHour();
                            currentHour.getClass();
                            int iIntValue = currentHour.intValue();
                            Integer currentMinute = ((TimePicker) view).getCurrentMinute();
                            currentMinute.getClass();
                            charSequenceValueOf = String.format("%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(iIntValue), Integer.valueOf(currentMinute.intValue())}, 2));
                        }
                    } else {
                        charSequenceValueOf = String.format("%04d-%02d-%02d", Arrays.copyOf(new Object[]{Integer.valueOf(((DatePicker) view).getYear()), Integer.valueOf(((DatePicker) view).getMonth()), Integer.valueOf(((DatePicker) view).getDayOfMonth())}, 3));
                    }
                } else {
                    if (((Spinner) view).getCount() <= 0 || (selectedItem = ((Spinner) view).getSelectedItem()) == null) {
                        charSequenceValueOf = null;
                        break;
                    }
                    charSequenceValueOf = selectedItem.toString();
                }
            } else {
                charSequenceValueOf = ((TextView) view).getText();
                if (view instanceof Switch) {
                    charSequenceValueOf = ((Switch) view).isChecked() ? "1" : "0";
                }
            }
            return (charSequenceValueOf == null || (string = charSequenceValueOf.toString()) == null) ? "" : string;
        } catch (Throwable th) {
            com.facebook.internal.instrument.crashshield.a.a(th, e.class);
            return null;
        }
    }

    public static final void n(View view, JSONObject jSONObject) {
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(e.class)) {
            return;
        }
        try {
            view.getClass();
            try {
                String strJ = j(view);
                String strH = h(view);
                Object tag = view.getTag();
                CharSequence contentDescription = view.getContentDescription();
                jSONObject.put("classname", view.getClass().getCanonicalName());
                jSONObject.put("classtypebitmask", c(view));
                jSONObject.put("id", view.getId());
                if (d.b(view)) {
                    jSONObject.put(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "");
                    jSONObject.put("is_user_input", true);
                } else {
                    jSONObject.put(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, x.D(x.F0(strJ)));
                }
                jSONObject.put("hint", x.D(x.F0(strH)));
                if (tag != null) {
                    jSONObject.put("tag", x.D(x.F0(tag.toString())));
                }
                if (contentDescription != null) {
                    jSONObject.put(AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, x.D(x.F0(contentDescription.toString())));
                }
                jSONObject.put("dimension", f16011a.e(view));
            } catch (JSONException unused) {
                k kVar = k.f16347a;
            }
        } catch (Throwable th) {
            com.facebook.internal.instrument.crashshield.a.a(th, e.class);
        }
    }

    public final JSONObject e(View view) {
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(this)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(ComposeSessionReplayConstants.CSS.TOP, view.getTop());
                jSONObject.put("left", view.getLeft());
                jSONObject.put(ComposeSessionReplayConstants.CSS.WIDTH, view.getWidth());
                jSONObject.put(ComposeSessionReplayConstants.CSS.HEIGHT, view.getHeight());
                jSONObject.put("scrollx", view.getScrollX());
                jSONObject.put("scrolly", view.getScrollY());
                jSONObject.put("visibility", view.getVisibility());
                return jSONObject;
            } catch (JSONException e2) {
                LogInstrumentation.e("com.facebook.appevents.codeless.internal.e", "Failed to create JSONObject for dimension.", e2);
                return jSONObject;
            }
        } catch (Throwable th) {
            com.facebook.internal.instrument.crashshield.a.a(th, this);
            return null;
        }
    }

    public final View k(View view, float[] fArr) {
        if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(this)) {
            try {
                l();
                Method method = f16012c;
                if (method != null && view != null) {
                    try {
                        Object objInvoke = method.invoke(null, fArr, view);
                        objInvoke.getClass();
                        View view2 = (View) objInvoke;
                        if (view2.getId() > 0) {
                            Object parent = view2.getParent();
                            parent.getClass();
                            return (View) parent;
                        }
                    } catch (IllegalAccessException unused) {
                        k kVar = k.f16347a;
                    } catch (InvocationTargetException unused2) {
                        k kVar2 = k.f16347a;
                    }
                }
            } catch (Throwable th) {
                com.facebook.internal.instrument.crashshield.a.a(th, this);
                return null;
            }
        }
        return null;
    }

    public final void l() {
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(this)) {
            return;
        }
        try {
            if (f16012c != null) {
                return;
            }
            try {
                Method declaredMethod = Class.forName("com.facebook.react.uimanager.TouchTargetHelper").getDeclaredMethod("findTouchTargetView", float[].class, ViewGroup.class);
                f16012c = declaredMethod;
                if (declaredMethod == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                declaredMethod.setAccessible(true);
            } catch (ClassNotFoundException unused) {
                k kVar = k.f16347a;
            } catch (NoSuchMethodException unused2) {
                k kVar2 = k.f16347a;
            }
        } catch (Throwable th) {
            com.facebook.internal.instrument.crashshield.a.a(th, this);
        }
    }

    public final boolean m(View view, View view2) {
        Set set = com.facebook.internal.instrument.crashshield.a.f16296a;
        if (set.contains(this)) {
            return false;
        }
        try {
            view.getClass();
            if (!view.getClass().getName().equals("com.facebook.react.views.view.ReactViewGroup")) {
                return false;
            }
            float[] fArr = null;
            if (!set.contains(this)) {
                try {
                    int[] iArr = new int[2];
                    view.getLocationOnScreen(iArr);
                    fArr = new float[]{iArr[0], iArr[1]};
                } catch (Throwable th) {
                    com.facebook.internal.instrument.crashshield.a.a(th, this);
                }
            }
            View viewK = k(view2, fArr);
            return viewK != null && viewK.getId() == view.getId();
        } catch (Throwable th2) {
            com.facebook.internal.instrument.crashshield.a.a(th2, this);
            return false;
        }
    }
}
