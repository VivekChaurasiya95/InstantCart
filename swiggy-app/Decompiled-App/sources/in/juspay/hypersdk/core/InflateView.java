package in.juspay.hypersdk.core;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.TimeInterpolator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.media.MediaPlayer;
import android.net.Uri;
import android.text.Editable;
import android.text.InputFilter;
import android.text.Spanned;
import android.text.TextWatcher;
import android.util.Pair;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.BounceInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import android.view.animation.PathInterpolator;
import android.widget.AdapterView;
import android.widget.CalendarView;
import android.widget.EditText;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupMenu;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.payu.threedsbase.constants.APIConstants;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import in.juspay.hyper.core.ExecutorManager;
import in.juspay.hyperlottie.LottieAnimation;
import in.juspay.hypersdk.mystique.AccordionLayout;
import in.juspay.hypersdk.mystique.AnimationHolder;
import in.juspay.hypersdk.mystique.BottomSheetLayout;
import in.juspay.hypersdk.mystique.Callback;
import in.juspay.hypersdk.mystique.OnScroll;
import in.juspay.hypersdk.mystique.SecureActionCallback;
import in.juspay.hypersdk.mystique.SwypeLayout;
import in.juspay.hypersdk.mystique.SwypeScroll;
import java.io.BufferedInputStream;
import java.io.File;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class InflateView {
    private static final String ARG_TYPE_SPLIT = "_";
    private static final Pattern COMMAND_SPLIT;
    private static final String FUNCTION_ARG_SPLIT = ",";
    private static final Pattern FUNCTION_ARG_SPLIT_ESCAPE;
    private static final String FUNCTION_ARG_START = ":";
    private static final String KEYWORD_SPLIT = "->";
    private static final String LOG_TAG = "in.juspay.hypersdk.core.InflateView";
    private static final Map<Class<?>, Class<?>> PRIMITIVE_TYPES;
    private static final String SETTER_EQUALS = "=";

    @NonNull
    private final AnimationHolder animationHolder;

    @NonNull
    protected final DuiCallback duiCallback;

    @NonNull
    protected final DynamicUI dynamicUI;
    private LottieAnimation lottieAnimation;
    private PopupMenu popUpMenu;
    private float swipeEndX;
    private float swipeEndY;
    private float swipeStartX;
    private float swipeStartY;

    @NonNull
    private final HashMap<Cmd, Method> functionCache = new HashMap<>();

    @NonNull
    protected HashMap<String, Object> state = new HashMap<>();
    private String currViewId = "-1";
    private String lastCommand = "";
    private String currView = "";
    private String fileOrigin = "";
    private boolean useAppContext = false;

    /* JADX INFO: renamed from: in.juspay.hypersdk.core.InflateView$2, reason: invalid class name */
    public class AnonymousClass2 implements TextureView.SurfaceTextureListener {
        private boolean isDrawn = false;
        final /* synthetic */ Context val$context;
        final /* synthetic */ MediaPlayer val$mMediaPlayer;
        final /* synthetic */ JSONObject val$properties;
        final /* synthetic */ Uri val$uri;

        public AnonymousClass2(MediaPlayer mediaPlayer, Context context, Uri uri, JSONObject jSONObject) {
            this.val$mMediaPlayer = mediaPlayer;
            this.val$context = context;
            this.val$uri = uri;
            this.val$properties = jSONObject;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(@NonNull SurfaceTexture surfaceTexture, int i2, int i3) {
            if (this.isDrawn) {
                return;
            }
            try {
                this.isDrawn = true;
                this.val$mMediaPlayer.reset();
                this.val$mMediaPlayer.setDataSource(this.val$context, this.val$uri);
                this.val$mMediaPlayer.setSurface(new Surface(surfaceTexture));
                this.val$mMediaPlayer.prepareAsync();
                if (this.val$properties.optBoolean("autoloop", false)) {
                    this.val$mMediaPlayer.setLooping(true);
                }
                final MediaPlayer mediaPlayer = this.val$mMediaPlayer;
                mediaPlayer.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: in.juspay.hypersdk.core.e0
                    @Override // android.media.MediaPlayer.OnPreparedListener
                    public final void onPrepared(MediaPlayer mediaPlayer2) {
                        mediaPlayer.start();
                    }
                });
            } catch (Exception e2) {
                InflateView.this.dynamicUI.getLogger().e("TextureView", "Exception in TextureView: " + e2);
            }
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(@NonNull SurfaceTexture surfaceTexture) {
            try {
                this.val$mMediaPlayer.stop();
                this.val$mMediaPlayer.release();
                return true;
            } catch (Exception unused) {
                return true;
            }
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(@NonNull SurfaceTexture surfaceTexture, int i2, int i3) {
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(@NonNull SurfaceTexture surfaceTexture) {
        }
    }

    public static class Cmd {
        private final Class<?>[] args;
        private final Class<?> clazz;
        private final String functionName;

        public Cmd(Class<?> cls, String str, Class<?>[] clsArr) {
            this.clazz = cls;
            this.functionName = str;
            this.args = clsArr;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            Cmd cmd = (Cmd) obj;
            if (this.clazz.equals(cmd.clazz) && this.functionName.equals(cmd.functionName)) {
                return Arrays.equals(this.args, cmd.args);
            }
            return false;
        }

        public int hashCode() {
            int iB = defpackage.w.b(this.clazz.hashCode() * 31, 31, this.functionName);
            Class<?>[] clsArr = this.args;
            return iB + (clsArr != null ? Arrays.hashCode(clsArr) : 0);
        }
    }

    static {
        Hashtable hashtable = new Hashtable();
        PRIMITIVE_TYPES = hashtable;
        FUNCTION_ARG_SPLIT_ESCAPE = Pattern.compile("(?<!\\\\)" + Pattern.quote(FUNCTION_ARG_SPLIT));
        COMMAND_SPLIT = Pattern.compile("(?<!\\\\)" + Pattern.quote(";"));
        hashtable.put(Boolean.class, Boolean.TYPE);
        hashtable.put(Character.class, Character.TYPE);
        hashtable.put(Byte.class, Byte.TYPE);
        hashtable.put(Short.class, Short.TYPE);
        hashtable.put(Integer.class, Integer.TYPE);
        hashtable.put(Long.class, Long.TYPE);
        hashtable.put(Float.class, Float.TYPE);
        hashtable.put(Double.class, Double.TYPE);
        hashtable.put(Void.class, Void.TYPE);
    }

    public InflateView(@NonNull final DynamicUI dynamicUI) {
        this.lottieAnimation = null;
        this.dynamicUI = dynamicUI;
        DuiCallback duiCallback = new DuiCallback() { // from class: in.juspay.hypersdk.core.InflateView.1
            @Override // in.juspay.hyper.core.JsCallback
            public void addJsToWebView(@NonNull String str) {
                dynamicUI.addJsToWebView(str);
            }

            @Override // in.juspay.hyper.core.JsCallback
            public String encodeUtfAndWrapDecode(String str, String str2) {
                return dynamicUI.encodeUtfAndWrapDecode(str, str2);
            }

            @Override // in.juspay.hypersdk.core.DuiCallback
            public InflateView getInflateView() {
                return dynamicUI.getInflateView();
            }

            @Override // in.juspay.hypersdk.core.DuiCallback
            public DuiLogger getLogger() {
                return dynamicUI.getLogger();
            }

            @Override // in.juspay.hypersdk.core.DuiCallback
            public void setInGlobalState(String str, Object obj) {
                dynamicUI.setGlobalState(str, obj);
            }
        };
        this.duiCallback = duiCallback;
        this.state.put("duiObj", dynamicUI);
        this.animationHolder = new AnimationHolder(duiCallback, dynamicUI.getAppContext().getResources().getDisplayMetrics().density);
        if (PaymentUtils.isClassAvailable("in.juspay.hyperlottie.LottieAnimation")) {
            this.lottieAnimation = new LottieAnimation(dynamicUI.getAppContext(), dynamicUI, dynamicUI.getBridgeComponents().getFileProviderInterface());
        }
    }

    private Object findAndSetField(Object obj, String str, String str2, boolean z) throws IllegalAccessException {
        Field field;
        try {
            field = obj.getClass().getField(str);
        } catch (NoSuchFieldException unused) {
            Field field2 = null;
            for (Field field3 : obj.getClass().getFields()) {
                if (field3.getName().equals(str)) {
                    field2 = field3;
                }
            }
            field = field2;
        }
        if (field != null) {
            field.set(obj, getValue(str2, z));
        } else {
            this.dynamicUI.getLogger().d(LOG_TAG, "Couldn't set field for " + str);
        }
        return obj;
    }

    private Method findMethodInClass(Class<?> cls, String str) {
        String str2;
        String str3;
        if (cls == null) {
            return null;
        }
        if (indexOf(str, FUNCTION_ARG_START, 0) != -1) {
            String[] strArrSubstr = substr(str, FUNCTION_ARG_START);
            str2 = strArrSubstr[0];
            str3 = strArrSubstr[1];
        } else {
            str2 = str;
            str3 = null;
        }
        return findMethodWithCmd(new Cmd(cls, str2, str3 != null ? parseTypeArguments(str3) : null));
    }

    private ObjectAnimator getAnimator(Object obj, PropertyValuesHolder[] propertyValuesHolderArr, JSONObject jSONObject) {
        boolean zHas = jSONObject.has("duration");
        float f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        float f3 = zHas ? (float) jSONObject.getDouble("duration") : 0.0f;
        if (jSONObject.has("delay")) {
            f2 = (float) jSONObject.getDouble("delay");
        }
        boolean z = false;
        int i2 = jSONObject.has("repeatCount") ? jSONObject.getInt("repeatCount") : 0;
        if (jSONObject.has("startImmediate") && jSONObject.getBoolean("startImmediate")) {
            z = true;
        }
        String string = jSONObject.has("easing") ? jSONObject.getString("easing") : "linear";
        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(obj, propertyValuesHolderArr);
        objectAnimatorOfPropertyValuesHolder.setDuration((long) f3);
        objectAnimatorOfPropertyValuesHolder.setStartDelay((long) f2);
        objectAnimatorOfPropertyValuesHolder.setRepeatCount(i2);
        objectAnimatorOfPropertyValuesHolder.setInterpolator(getEasing(string));
        if (z) {
            objectAnimatorOfPropertyValuesHolder.start();
        }
        return objectAnimatorOfPropertyValuesHolder;
    }

    private int getArgsLength(String str) {
        return FUNCTION_ARG_SPLIT_ESCAPE.split(str).length;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private <Any> Any getClassType(String str) {
        if (str != null) {
            String[] strArrSubstr = substr(str, "_");
            byte b = 0;
            String str2 = strArrSubstr[0];
            str2.getClass();
            switch (str2.hashCode()) {
                case -891988091:
                    if (!str2.equals("strget")) {
                        b = -1;
                    }
                    break;
                case 98:
                    b = !str2.equals("b") ? (byte) -1 : (byte) 1;
                    break;
                case 102:
                    b = !str2.equals("f") ? (byte) -1 : (byte) 2;
                    break;
                case PayU3DS2ErrorConstants.HASH_NULL_ERROR_CODE /* 105 */:
                    b = !str2.equals("i") ? (byte) -1 : (byte) 3;
                    break;
                case PayU3DS2ErrorConstants.HASH_ISSUE_ERROR_CODE /* 108 */:
                    b = !str2.equals("l") ? (byte) -1 : (byte) 4;
                    break;
                case 115:
                    b = !str2.equals("s") ? (byte) -1 : (byte) 5;
                    break;
                case 3184:
                    b = !str2.equals("cs") ? (byte) -1 : (byte) 6;
                    break;
                case 3212:
                    b = !str2.equals("dp") ? (byte) -1 : (byte) 7;
                    break;
                case 3677:
                    b = !str2.equals("sp") ? (byte) -1 : (byte) 8;
                    break;
                case 96798:
                    b = !str2.equals("apm") ? (byte) -1 : (byte) 9;
                    break;
                case 98855:
                    b = !str2.equals("ctx") ? (byte) -1 : (byte) 10;
                    break;
                case 99674:
                    b = !str2.equals("dpf") ? (byte) -1 : (byte) 11;
                    break;
                case 102230:
                    b = !str2.equals("get") ? (byte) -1 : (byte) 12;
                    break;
                case 3392903:
                    b = !str2.equals("null") ? (byte) -1 : (byte) 13;
                    break;
                default:
                    b = -1;
                    break;
            }
            Any any = (Any) Float.TYPE;
            switch (b) {
                case 0:
                case 6:
                    return CharSequence.class;
                case 1:
                    return (Any) Boolean.TYPE;
                case 2:
                    return any;
                case 3:
                case 7:
                    return (Any) Integer.TYPE;
                case 4:
                    return (Any) Long.TYPE;
                case 5:
                    return String.class;
                case 8:
                    return Float.class;
                case 9:
                    return (Any) this.dynamicUI.getApplicationManager();
                case 10:
                    return Context.class;
                case 12:
                    Object obj = this.state.get(strArrSubstr[1]);
                    if (obj != null) {
                        return (Any) obj.getClass();
                    }
                    DuiLogger logger = this.dynamicUI.getLogger();
                    StringBuilder sbV = defpackage.w.v(" isNull : fn__getClassType - ", str, " ");
                    sbV.append(getErrorDetails());
                    logger.e("WARNING", sbV.toString());
                    Callback errorCallback = this.dynamicUI.getErrorCallback();
                    StringBuilder sbV2 = defpackage.w.v(" isNull : fn__getClassType - ", str, " ");
                    sbV2.append(getErrorDetails());
                    errorCallback.onError("WARNING", sbV2.toString());
                    break;
                case 11:
                    return any;
                case 13:
                    return null;
                default:
                    try {
                        return (Any) getClassName(str2);
                    } catch (ClassNotFoundException unused) {
                        DuiLogger logger2 = this.dynamicUI.getLogger();
                        StringBuilder sbW = defpackage.w.w(" no class with name ", str2, " : fn__getClassType - ", str, " ");
                        sbW.append(getErrorDetails());
                        logger2.e("WARNING", sbW.toString());
                        Callback errorCallback2 = this.dynamicUI.getErrorCallback();
                        StringBuilder sbW2 = defpackage.w.w(" no class with name ", str2, " : fn__getClassType - ", str, " ");
                        sbW2.append(getErrorDetails());
                        errorCallback2.onError("WARNING", sbW2.toString());
                    }
                    break;
            }
        } else {
            this.dynamicUI.getLogger().e("WARNING", " isNull : fn__getClassType -  toConvert " + getErrorDetails());
            this.dynamicUI.getErrorCallback().onError("WARNING", " isNull : fn__getClassType -  toConvert " + getErrorDetails());
        }
        return String.class;
    }

    private Context getContext() {
        boolean z = this.useAppContext;
        DynamicUI dynamicUI = this.dynamicUI;
        return z ? dynamicUI.getAppContext() : dynamicUI.getActivity();
    }

    private TimeInterpolator getCustomEasing(String str, final float[] fArr) {
        str.getClass();
        if (str.equals("bezier")) {
            return new PathInterpolator(fArr[0], fArr[1], fArr[2], fArr[3]);
        }
        return !str.equals("spring") ? new LinearInterpolator() : new TimeInterpolator() { // from class: in.juspay.hypersdk.core.s
            @Override // android.animation.TimeInterpolator
            public final float getInterpolation(float f2) {
                return InflateView.lambda$getCustomEasing$13(fArr, f2);
            }
        };
    }

    private TimeInterpolator getEasing(String str) {
        str.getClass();
        switch (str) {
            case "ease-in":
                return new AccelerateInterpolator();
            case "bounce":
                return new BounceInterpolator();
            case "linear":
                return new LinearInterpolator();
            case "ease-out":
                return new DecelerateInterpolator();
            case "ease-in-out":
                return new AccelerateDecelerateInterpolator();
            default:
                try {
                    if (str.contains("[")) {
                        String strSubstring = str.substring(0, str.indexOf("["));
                        JSONArray jSONArray = new JSONArray(str.substring(str.indexOf("[")));
                        int length = jSONArray.length();
                        float[] fArr = new float[length];
                        for (int i2 = 0; i2 < length; i2++) {
                            fArr[i2] = (float) jSONArray.getDouble(i2);
                        }
                        return getCustomEasing(strSubstring, fArr);
                    }
                } catch (JSONException unused) {
                }
                return new LinearInterpolator();
        }
    }

    private <Any> Any getValue(String str, boolean z) {
        DynamicUI dynamicUI = this.dynamicUI;
        if (str == null) {
            dynamicUI.getLogger().e("WARNING", " isNull : fn__getValue - value " + getErrorDetails());
            this.dynamicUI.getErrorCallback().onError("WARNING", " isNull : fn__getValue - value " + getErrorDetails());
            return null;
        }
        dynamicUI.getLogger().d("getValue!", str);
        String[] strArrSubstr = substr(str, "_");
        String str2 = strArrSubstr[0];
        String strReplace = strArrSubstr[1];
        if (strReplace.indexOf(92) != -1 && strReplace.contains(";")) {
            strReplace = strReplace.replace("\\\\;", ";");
        }
        if (strReplace.indexOf(92) != -1 && strReplace.contains("_")) {
            strReplace = strReplace.replace("\\\\_", "_");
        }
        if (strReplace.indexOf(92) != -1 && strReplace.contains(FUNCTION_ARG_START)) {
            strReplace = strReplace.replace("\\\\:", FUNCTION_ARG_START);
        }
        if (strReplace.indexOf(92) != -1 && strReplace.contains(FUNCTION_ARG_SPLIT)) {
            strReplace = strReplace.replace("\\\\,", FUNCTION_ARG_SPLIT);
        }
        if (strReplace.indexOf(92) != -1 && strReplace.contains(SETTER_EQUALS)) {
            strReplace = strReplace.replace("\\\\=", SETTER_EQUALS);
        }
        return (Any) getValueNew(str2, strReplace);
    }

    private int indexOf(String str, String str2, int i2) {
        int iIndexOf = str.substring(i2).indexOf(str2);
        if (iIndexOf != -1 && iIndexOf != 0 && iIndexOf < str.length()) {
            int i3 = iIndexOf + i2;
            if (str.charAt(i3 - 1) == '\\') {
                return indexOf(str, str2, str2.length() + i3);
            }
        }
        return iIndexOf == -1 ? iIndexOf : iIndexOf + i2;
    }

    public static boolean isWrappedPrimitiveType(Class<?> cls) {
        return PRIMITIVE_TYPES.containsKey(cls);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$dismissPopUp$14() {
        PopupMenu popupMenu = this.popUpMenu;
        if (popupMenu != null) {
            popupMenu.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ float lambda$getCustomEasing$13(float[] fArr, float f2) {
        double dPow = Math.pow(2.0d, (-10.0f) * f2);
        float f3 = fArr[0];
        return ((float) (Math.sin((6.283185307179586d / ((double) f3)) * ((double) (f2 - (f3 / 4.0f)))) * dPow)) + 1.0f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ CharSequence lambda$parseKeys$0(String str, CharSequence charSequence, int i2, int i3, Spanned spanned, int i4, int i5) {
        while (i2 < i3) {
            if (!Pattern.compile(str).matcher(String.valueOf(charSequence.charAt(i2))).matches()) {
                return "";
            }
            i2++;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ CharSequence lambda$parseKeys$1(String str, CharSequence charSequence, int i2, int i3, Spanned spanned, int i4, int i5) {
        Matcher matcher = Pattern.compile(str).matcher(spanned.subSequence(0, i4).toString() + ((Object) charSequence.subSequence(i2, i3)) + ((Object) spanned.subSequence(i5, spanned.length())));
        if (matcher.matches() || matcher.hitEnd()) {
            return null;
        }
        return (!charSequence.equals("") || i4 == i5) ? "" : spanned.subSequence(i4, i5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$parseKeys$10(String str, CalendarView calendarView, int i2, int i3, int i4) {
        this.dynamicUI.addJsToWebView(androidx.compose.ui.unit.a.h(i3, i4, "','", "');", androidx.activity.a.r(i2, "window.callUICallback('", str, "','", "','")));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$parseKeys$11(String str, MenuItem menuItem) {
        DynamicUI dynamicUI = this.dynamicUI;
        StringBuilder sbV = defpackage.w.v("window.callUICallback('", str, "', '");
        sbV.append(menuItem.getItemId());
        sbV.append("');");
        dynamicUI.addJsToWebView(sbV.toString());
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$parseKeys$2(String str, View view, int i2, KeyEvent keyEvent) {
        this.dynamicUI.addJsToWebView(androidx.compose.ui.unit.a.j(i2, "window.callUICallback('", str, "','", "');"));
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$parseKeys$3(String str, View view) {
        this.dynamicUI.addJsToWebView(defpackage.w.D("window.callUICallback('", str, "');"));
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$parseKeys$4(View view, boolean[] zArr, String str) {
        if (view.isShown()) {
            boolean globalVisibleRect = view.getGlobalVisibleRect(new Rect());
            int[] iArr = new int[2];
            view.getLocationOnScreen(iArr);
            boolean z = true;
            int height = view.getHeight() + iArr[1];
            Rect rect = new Rect();
            view.getRootView().getWindowVisibleDisplayFrame(rect);
            int i2 = rect.top;
            if (!globalVisibleRect && height > i2) {
                z = false;
            }
            if (zArr[0] != z) {
                zArr[0] = z;
                this.dynamicUI.addJsToWebView(com.google.android.gms.internal.ads.a.g("window.callUICallback('", str, "', ", z, ");"));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$parseKeys$5(String str, View view) {
        this.dynamicUI.addJsToWebView(defpackage.w.D("window.callUICallback('", str, "');"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$parseKeys$6(String str, String str2) {
        this.dynamicUI.addJsToWebView(androidx.camera.camera2.internal.l.q("window.callUICallback('", str, "', '", str2, "');"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$parseKeys$7(String str) {
        this.dynamicUI.addJsToWebView(defpackage.w.D("window.callUICallback('", str, "');"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$parseKeys$8(String str, AdapterView adapterView, View view, int i2, long j2) {
        this.dynamicUI.addJsToWebView(androidx.compose.ui.unit.a.j(i2, "window.callUICallback('", str, "',", ");"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$parseKeys$9(String str, View view, boolean z) {
        this.dynamicUI.addJsToWebView(com.google.android.gms.internal.ads.a.g("window.callUICallback('", str, "','", z, "');"));
    }

    private void normalTextChange(JSONObject jSONObject, Object obj) throws JSONException, IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        Method method = obj.getClass().getMethod("addTextChangedListener", TextWatcher.class);
        final String string = jSONObject.getString("onChange");
        method.invoke(obj, new TextWatcher() { // from class: in.juspay.hypersdk.core.InflateView.7
            private String previousText;

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
                this.previousText = charSequence.toString();
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
                if (this.previousText.equals(charSequence.toString())) {
                    return;
                }
                InflateView.this.dynamicUI.addJsToWebView("window.callUICallback('" + string + "', '" + ((Object) charSequence) + "');");
            }
        });
    }

    private Object[] parseArguments(String str, boolean z) {
        if (str == null || str.trim().equals("")) {
            return new Object[0];
        }
        ArrayList arrayList = new ArrayList();
        String[] strArrSplit = str.split("_");
        if (indexOf(str, FUNCTION_ARG_SPLIT, 0) == -1 || strArrSplit.length == 2) {
            arrayList.add(getValue(str, z));
        } else {
            for (String str2 : FUNCTION_ARG_SPLIT_ESCAPE.split(str)) {
                arrayList.add(getValue(str2, z));
            }
        }
        return arrayList.toArray();
    }

    private Class<?>[] parseTypeArguments(String str) {
        if (str == null) {
            return null;
        }
        String[] strArrSplit = str.split("_");
        if (indexOf(str, FUNCTION_ARG_SPLIT, 0) != -1 && strArrSplit.length != 2) {
            String[] strArrSplit2 = FUNCTION_ARG_SPLIT_ESCAPE.split(str);
            if (strArrSplit2.length > 1) {
                Class<?>[] clsArr = new Class[strArrSplit2.length];
                for (int i2 = 0; i2 < strArrSplit2.length; i2++) {
                    clsArr[i2] = (Class) getClassType(strArrSplit2[i2]);
                }
                return clsArr;
            }
        }
        return new Class[]{(Class) getClassType(str)};
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:131:0x0390  */
    /* JADX WARN: Code duplicated, block: B:147:0x0424  */
    /* JADX WARN: Code duplicated, block: B:149:0x043d  */
    private Object runCommand(Object obj, Object obj2, String str, boolean z) throws IllegalAccessException, NoSuchFieldException, InvocationTargetException {
        String str2;
        String str3;
        String str4;
        String str5;
        Object objInvoke;
        Object obj3;
        this.lastCommand = str;
        if (indexOf(str, KEYWORD_SPLIT, 0) == -1) {
            if (obj2 == null) {
                if (indexOf(str, FUNCTION_ARG_START, 0) != -1) {
                    return findMethodInClass(obj.getClass(), str).invoke(obj, parseArguments(substr(str, FUNCTION_ARG_START)[1], z));
                }
                return findMethodInClass(obj.getClass(), str).invoke(obj, null);
            }
            if (indexOf(str, FUNCTION_ARG_START, 0) != -1) {
                return findMethodInClass(obj2.getClass(), str).invoke(obj2, parseArguments(substr(str, FUNCTION_ARG_START)[1], z));
            }
            return findMethodInClass(obj2.getClass(), str).invoke(obj2, null);
        }
        String str6 = substr(str, KEYWORD_SPLIT)[0];
        if (indexOf(str6, "_", 0) == -1 || !str6.startsWith("get")) {
            str2 = null;
        } else {
            String[] strArrSubstr = substr(str6, "_");
            str2 = strArrSubstr[1];
            str6 = strArrSubstr[0];
        }
        if (indexOf(str, FUNCTION_ARG_START, 0) != -1) {
            str3 = substr(str, KEYWORD_SPLIT)[1];
            String[] strArrSubstr2 = substr(str3, FUNCTION_ARG_START);
            str4 = strArrSubstr2[0];
            str5 = strArrSubstr2[1];
        } else {
            str3 = substr(str, KEYWORD_SPLIT)[1];
            str4 = str3;
            str5 = null;
        }
        str6.getClass();
        switch (str6) {
            case "parent":
                Method methodFindMethodInClass = findMethodInClass(obj.getClass(), str3);
                if (str5 != null) {
                    if (methodFindMethodInClass != null) {
                        return methodFindMethodInClass.invoke(obj, parseArguments(str5, z));
                    }
                    DuiLogger logger = this.dynamicUI.getLogger();
                    StringBuilder sbV = defpackage.w.v(" isNull : fn__runCommand - parent  classMethodDetails ", str3, " ");
                    sbV.append(getErrorDetails());
                    logger.e("WARNING", sbV.toString());
                    Callback errorCallback = this.dynamicUI.getErrorCallback();
                    StringBuilder sbV2 = defpackage.w.v(" isNull : fn__runCommand - parent  classMethodDetails ", str3, " ");
                    sbV2.append(getErrorDetails());
                    errorCallback.onError("WARNING", sbV2.toString());
                    return obj2;
                }
                if (methodFindMethodInClass != null) {
                    return methodFindMethodInClass.invoke(obj, null);
                }
                DuiLogger logger2 = this.dynamicUI.getLogger();
                StringBuilder sbV3 = defpackage.w.v(" isNull : fn__runCommand - parent  classMethodDetails ", str3, " ");
                sbV3.append(getErrorDetails());
                logger2.e("WARNING", sbV3.toString());
                Callback errorCallback2 = this.dynamicUI.getErrorCallback();
                StringBuilder sbV4 = defpackage.w.v(" isNull : fn__runCommand - parent classMethodDetails  ", str3, " ");
                sbV4.append(getErrorDetails());
                errorCallback2.onError("WARNING", sbV4.toString());
                return obj2;
            case "apm":
                Method methodFindMethodInClass2 = findMethodInClass(this.dynamicUI.getApplicationManager().getClass(), str3);
                if (str5 != null) {
                    DynamicUI dynamicUI = this.dynamicUI;
                    if (methodFindMethodInClass2 != null) {
                        objInvoke = methodFindMethodInClass2.invoke(dynamicUI.getApplicationManager(), parseArguments(str5, z));
                    } else {
                        DuiLogger logger3 = dynamicUI.getLogger();
                        StringBuilder sbV5 = defpackage.w.v(" isNull : fn__runCommand - applicationManager  classMethodDetails ", str3, " ");
                        sbV5.append(getErrorDetails());
                        logger3.e("WARNING", sbV5.toString());
                        Callback errorCallback3 = this.dynamicUI.getErrorCallback();
                        StringBuilder sbV6 = defpackage.w.v(" isNull : fn__runCommand - applicationManager  classMethodDetails ", str3, " ");
                        sbV6.append(getErrorDetails());
                        errorCallback3.onError("WARNING", sbV6.toString());
                        objInvoke = obj2;
                    }
                } else {
                    DynamicUI dynamicUI2 = this.dynamicUI;
                    if (methodFindMethodInClass2 != null) {
                        objInvoke = methodFindMethodInClass2.invoke(dynamicUI2.getApplicationManager(), null);
                    } else {
                        DuiLogger logger4 = dynamicUI2.getLogger();
                        StringBuilder sbV7 = defpackage.w.v(" isNull : fn__runCommand - applicationManager classMethodDetails  ", str3, " ");
                        sbV7.append(getErrorDetails());
                        logger4.e("WARNING", sbV7.toString());
                        Callback errorCallback4 = this.dynamicUI.getErrorCallback();
                        StringBuilder sbV8 = defpackage.w.v(" isNull : fn__runCommand - applicationManager classMethodDetails  ", str3, " ");
                        sbV8.append(getErrorDetails());
                        errorCallback4.onError("WARNING", sbV8.toString());
                        objInvoke = obj2;
                    }
                }
                if (str2 != null) {
                    obj3 = this.state.get(str2);
                    if (indexOf(str4, "_", 0) != -1 && obj3 != null) {
                        Method methodFindMethodInClass3 = findMethodInClass(obj3.getClass(), str3);
                        if (str5 != null) {
                            if (methodFindMethodInClass3 != null) {
                                return methodFindMethodInClass3.invoke(obj3, parseArguments(str5, z));
                            }
                            DuiLogger logger5 = this.dynamicUI.getLogger();
                            StringBuilder sbV9 = defpackage.w.v(" isNull : fn__runCommand - get classMethodDetails ", str3, " ");
                            sbV9.append(getErrorDetails());
                            logger5.e("WARNING", sbV9.toString());
                            Callback errorCallback5 = this.dynamicUI.getErrorCallback();
                            StringBuilder sbV10 = defpackage.w.v(" isNull : fn__runCommand - get classMethodDetails ", str3, " ");
                            sbV10.append(getErrorDetails());
                            errorCallback5.onError("WARNING", sbV10.toString());
                            return objInvoke;
                        }
                        if (methodFindMethodInClass3 != null) {
                            return methodFindMethodInClass3.invoke(obj3, null);
                        }
                        DuiLogger logger6 = this.dynamicUI.getLogger();
                        StringBuilder sbV11 = defpackage.w.v(" isNull : fn__runCommand - get classMethodDetails : ", str3, " ");
                        sbV11.append(getErrorDetails());
                        logger6.e("WARNING", sbV11.toString());
                        Callback errorCallback6 = this.dynamicUI.getErrorCallback();
                        StringBuilder sbV12 = defpackage.w.v(" isNull : fn__runCommand - get classMethodDetails : ", str3, " ");
                        sbV12.append(getErrorDetails());
                        errorCallback6.onError("WARNING", sbV12.toString());
                        return objInvoke;
                    }
                    if (obj3 != null) {
                        return findAndSetField(this.state.get(str2), substr(str4, "_")[1], substr(str3, FUNCTION_ARG_START)[1], z);
                    }
                    DuiLogger logger7 = this.dynamicUI.getLogger();
                    StringBuilder sbV13 = defpackage.w.v(" isNull : fn__runCommand - get_", str2, " is null ");
                    sbV13.append(getErrorDetails());
                    logger7.e("WARNING", sbV13.toString());
                    Callback errorCallback7 = this.dynamicUI.getErrorCallback();
                    StringBuilder sbV14 = defpackage.w.v(" isNull : fn__runCommand - get_", str2, " is null ");
                    sbV14.append(getErrorDetails());
                    errorCallback7.onError("WARNING", sbV14.toString());
                }
                return objInvoke;
            case "ctx":
                Context activity = this.dynamicUI.getActivity();
                if (activity == null) {
                    activity = this.dynamicUI.getAppContext();
                }
                Method methodFindMethodInClass4 = findMethodInClass(activity.getClass(), str3);
                if (str5 != null) {
                    if (methodFindMethodInClass4 != null) {
                        return methodFindMethodInClass4.invoke(activity, parseArguments(str5, z));
                    }
                    DuiLogger logger8 = this.dynamicUI.getLogger();
                    StringBuilder sbV15 = defpackage.w.v(" isNull : fn__runCommand - ctx  classMethodDetails ", str3, " ");
                    sbV15.append(getErrorDetails());
                    logger8.e("WARNING", sbV15.toString());
                    Callback errorCallback8 = this.dynamicUI.getErrorCallback();
                    StringBuilder sbV16 = defpackage.w.v(" isNull : fn__runCommand - ctx  classMethodDetails ", str3, " ");
                    sbV16.append(getErrorDetails());
                    errorCallback8.onError("WARNING", sbV16.toString());
                    return obj2;
                }
                if (methodFindMethodInClass4 != null) {
                    return methodFindMethodInClass4.invoke(activity, null);
                }
                DuiLogger logger9 = this.dynamicUI.getLogger();
                StringBuilder sbV17 = defpackage.w.v(" isNull : fn__runCommand - ctx classMethodDetails  ", str3, " ");
                sbV17.append(getErrorDetails());
                logger9.e("WARNING", sbV17.toString());
                Callback errorCallback9 = this.dynamicUI.getErrorCallback();
                StringBuilder sbV18 = defpackage.w.v(" isNull : fn__runCommand - ctx classMethodDetails  ", str3, " ");
                sbV18.append(getErrorDetails());
                errorCallback9.onError("WARNING", sbV18.toString());
                return obj2;
            case "get":
                objInvoke = obj2;
                if (str2 != null) {
                    obj3 = this.state.get(str2);
                    if (indexOf(str4, "_", 0) != -1) {
                    }
                    if (obj3 != null) {
                        return findAndSetField(this.state.get(str2), substr(str4, "_")[1], substr(str3, FUNCTION_ARG_START)[1], z);
                    }
                    DuiLogger logger10 = this.dynamicUI.getLogger();
                    StringBuilder sbV19 = defpackage.w.v(" isNull : fn__runCommand - get_", str2, " is null ");
                    sbV19.append(getErrorDetails());
                    logger10.e("WARNING", sbV19.toString());
                    Callback errorCallback10 = this.dynamicUI.getErrorCallback();
                    StringBuilder sbV110 = defpackage.w.v(" isNull : fn__runCommand - get_", str2, " is null ");
                    sbV110.append(getErrorDetails());
                    errorCallback10.onError("WARNING", sbV110.toString());
                }
                return objInvoke;
            case "infl":
                Method methodFindMethodInClass5 = findMethodInClass(getClass(), str3);
                if (str5 != null) {
                    if (methodFindMethodInClass5 != null) {
                        return methodFindMethodInClass5.invoke(this, parseArguments(str5, z));
                    }
                    DuiLogger logger11 = this.dynamicUI.getLogger();
                    StringBuilder sbV20 = defpackage.w.v(" isNull : fn__runCommand - infl  classMethodDetails ", str3, " ");
                    sbV20.append(getErrorDetails());
                    logger11.e("WARNING", sbV20.toString());
                    Callback errorCallback11 = this.dynamicUI.getErrorCallback();
                    StringBuilder sbV21 = defpackage.w.v(" isNull : fn__runCommand - infl  classMethodDetails ", str3, " ");
                    sbV21.append(getErrorDetails());
                    errorCallback11.onError("WARNING", sbV21.toString());
                    return obj2;
                }
                if (methodFindMethodInClass5 != null) {
                    return methodFindMethodInClass5.invoke(this, null);
                }
                DuiLogger logger12 = this.dynamicUI.getLogger();
                StringBuilder sbV22 = defpackage.w.v(" isNull : fn__runCommand - infl classMethodDetails  ", str3, " ");
                sbV22.append(getErrorDetails());
                logger12.e("WARNING", sbV22.toString());
                Callback errorCallback12 = this.dynamicUI.getErrorCallback();
                StringBuilder sbV23 = defpackage.w.v(" isNull : fn__runCommand - infl classMethodDetails  ", str3, " ");
                sbV23.append(getErrorDetails());
                errorCallback12.onError("WARNING", sbV23.toString());
                return obj2;
            case "this":
                Method methodFindMethodInClass6 = findMethodInClass(obj.getClass(), str3);
                if (str5 != null) {
                    if (methodFindMethodInClass6 != null) {
                        return methodFindMethodInClass6.invoke(obj, parseArguments(str5, z));
                    }
                    DuiLogger logger13 = this.dynamicUI.getLogger();
                    StringBuilder sbV24 = defpackage.w.v(" isNull : fn__runCommand - classMethodDetails  ", str3, " ");
                    sbV24.append(getErrorDetails());
                    logger13.e("WARNING", sbV24.toString());
                    Callback errorCallback13 = this.dynamicUI.getErrorCallback();
                    StringBuilder sbV25 = defpackage.w.v(" isNull : fn__runCommand - classMethodDetails  ", str3, " ");
                    sbV25.append(getErrorDetails());
                    errorCallback13.onError("WARNING", sbV25.toString());
                    return obj2;
                }
                if (methodFindMethodInClass6 != null) {
                    return methodFindMethodInClass6.invoke(obj, null);
                }
                DuiLogger logger14 = this.dynamicUI.getLogger();
                StringBuilder sbV26 = defpackage.w.v(" isNull : fn__runCommand - this  classMethodDetails ", str3, " ");
                sbV26.append(getErrorDetails());
                logger14.e("WARNING", sbV26.toString());
                Callback errorCallback14 = this.dynamicUI.getErrorCallback();
                StringBuilder sbV27 = defpackage.w.v(" isNull : fn__runCommand - this  classMethodDetails ", str3, " ");
                sbV27.append(getErrorDetails());
                errorCallback14.onError("WARNING", sbV27.toString());
                return obj2;
            default:
                if (indexOf(str4, "var_", 0) != -1) {
                    Field declaredField = getClassName(str4).getDeclaredField(substr(str4, "_")[1]);
                    declaredField.setAccessible(true);
                    declaredField.set(null, getValue(substr(str3, FUNCTION_ARG_START)[1], z));
                    return obj2;
                }
                if (str3.equals("new") || substr(str3, FUNCTION_ARG_START)[0].equals("new")) {
                    if (str5 == null) {
                        return getClassName(str6).newInstance();
                    }
                    if (str6.equals("in.juspay.hypersdk.mystique.DuiInvocationHandler")) {
                        parseArguments(str5, z);
                        return obj2;
                    }
                    Class<?>[] typeArguments = parseTypeArguments(str5);
                    for (Constructor<?> constructor : getClassName(str6).getConstructors()) {
                        if (constructor.getParameterTypes().length == getArgsLength(str5) && matchTypes(constructor.getParameterTypes(), typeArguments)) {
                            return constructor.newInstance(parseArguments(str5, z));
                        }
                    }
                } else {
                    Method methodFindMethodInClass7 = findMethodInClass(getClassName(str6), str3);
                    if (methodFindMethodInClass7 != null) {
                        if (methodFindMethodInClass7.getName().equals("forName")) {
                            return getClassName((String) getValue(str5, z));
                        }
                        return str5 != null ? methodFindMethodInClass7.invoke(null, parseArguments(str5, z)) : methodFindMethodInClass7.invoke(null, null);
                    }
                }
                return obj2;
        }
    }

    private void separatorTextChange(JSONObject jSONObject, Object obj) throws JSONException, IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        obj.getClass().getMethod("addTextChangedListener", TextWatcher.class).invoke(obj, new TextWatcher(jSONObject, jSONObject.getString("onChange"), (EditText) obj) { // from class: in.juspay.hypersdk.core.InflateView.8
            private static final int TOTAL_DIGITS = 21;
            private static final int TOTAL_SYMBOLS = 26;
            private final char DIVIDER;
            private final int DIVIDER_MODULO;
            private final int DIVIDER_POSITION;
            private boolean executeTextChange;
            private String previousText;
            final /* synthetic */ EditText val$cardField;
            final /* synthetic */ String val$js;
            final /* synthetic */ JSONObject val$properties;

            {
                this.val$properties = jSONObject;
                this.val$js = str;
                this.val$cardField = editText;
                int i2 = jSONObject.getInt("separatorRepeat");
                this.DIVIDER_POSITION = i2;
                this.DIVIDER_MODULO = i2 + 1;
                this.DIVIDER = jSONObject.getString(in.swiggy.android.tejas.oldapi.models.order.t.TYPE_SEPARATOR).charAt(0);
                this.executeTextChange = true;
            }

            private String buildCorrectString(char[] cArr, int i2) {
                StringBuilder sb = new StringBuilder();
                for (int i3 = 0; i3 < cArr.length; i3++) {
                    char c2 = cArr[i3];
                    if (c2 != 0) {
                        sb.append(c2);
                        if (i3 > 0 && i3 < i2 - 1 && (i3 + 1) % this.DIVIDER_POSITION == 0) {
                            sb.append(this.DIVIDER);
                        }
                    }
                }
                return sb.toString();
            }

            private char[] getDigitArray(Editable editable) {
                char[] cArr = new char[TOTAL_DIGITS];
                int i2 = 0;
                for (int i3 = 0; i3 < editable.length() && i2 < TOTAL_DIGITS; i3++) {
                    char cCharAt = editable.charAt(i3);
                    if (Character.isDigit(cCharAt)) {
                        cArr[i2] = cCharAt;
                        i2++;
                    }
                }
                return cArr;
            }

            private boolean isInputCorrect(Editable editable) {
                boolean zIsDigit = editable.length() <= TOTAL_SYMBOLS;
                for (int i2 = 0; i2 < editable.length(); i2++) {
                    zIsDigit &= (i2 <= 0 || (i2 + 1) % this.DIVIDER_MODULO != 0) ? Character.isDigit(editable.charAt(i2)) : this.DIVIDER == editable.charAt(i2);
                }
                return zIsDigit;
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                if (editable.length() != 0 && this.val$cardField.isFocused() && !this.previousText.equals(editable.toString()) && this.executeTextChange) {
                    boolean z = this.previousText.length() > editable.length();
                    InputFilter[] filters = editable.getFilters();
                    editable.setFilters(new InputFilter[0]);
                    int selectionStart = this.val$cardField.getSelectionStart();
                    this.executeTextChange = false;
                    int i2 = selectionStart + 1;
                    if (i2 % this.DIVIDER_MODULO == 0 && z) {
                        editable.delete(selectionStart - 1, selectionStart);
                    }
                    if (!isInputCorrect(editable)) {
                        editable.replace(0, editable.length(), buildCorrectString(getDigitArray(editable), editable.length()));
                        if (editable.length() > 0 && this.DIVIDER == editable.charAt(editable.length() - 1) && z) {
                            editable.delete(editable.length() - 1, editable.length());
                        }
                    }
                    if (selectionStart != 0 && selectionStart % this.DIVIDER_MODULO == 0 && editable.length() > selectionStart && !z) {
                        this.val$cardField.setSelection(i2);
                    }
                    this.executeTextChange = true;
                    editable.setFilters(filters);
                }
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
                this.previousText = charSequence.toString();
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
                if (this.previousText.equals(charSequence.toString()) || !this.executeTextChange) {
                    return;
                }
                InflateView.this.dynamicUI.addJsToWebView("window.callUICallback('" + this.val$js + "', '" + ((Object) charSequence) + "');");
            }
        });
    }

    private String[] substr(String str, String str2) {
        int iIndexOf = indexOf(str, str2, 0);
        return iIndexOf == -1 ? new String[]{str} : new String[]{str.substring(0, iIndexOf), str.substring(str2.length() + iIndexOf)};
    }

    private Method tryExactMatch(Class<?> cls, String str, Class<?>[] clsArr) {
        return cls.getMethod(str, clsArr);
    }

    private Method tryMultiAgrumentDeepMatch(Class<?> cls, String str, Class<?>[] clsArr) {
        if ("undefined".equals(str)) {
            return null;
        }
        this.dynamicUI.getLogger().d(LOG_TAG, "tryMultiAgrumentDeepMatch reached. Beware slow function.. " + cls.toString() + " : " + str + " : " + clsArr.length);
        for (Method method : cls.getMethods()) {
            if (method.getName().equals(str) && method.getParameterTypes().length == clsArr.length && matchTypes(method.getParameterTypes(), clsArr)) {
                return method;
            }
        }
        return null;
    }

    private Method trySingleArgumentDeepMatch(Class<?> cls, String str, Class<?> cls2) {
        if (isWrappedPrimitiveType(cls2)) {
            try {
                return cls.getMethod(str, PRIMITIVE_TYPES.get(cls2));
            } catch (NoSuchMethodException unused) {
            }
        }
        do {
            for (Class<?> cls3 : cls2.getInterfaces()) {
                try {
                    return cls.getMethod(str, cls3);
                } catch (NoSuchMethodException unused2) {
                }
            }
            try {
                return cls.getMethod(str, cls2);
            } catch (NoSuchMethodException unused3) {
                cls2 = cls2.getSuperclass();
            }
        } while (cls2 != null);
        this.dynamicUI.getLogger().e(LOG_TAG, "Never reach here");
        return null;
    }

    @NonNull
    @Keep
    public Boolean containsInState(String str) {
        return Boolean.valueOf(this.state.containsKey(str));
    }

    @Keep
    public void convertAndStoreArray(ArrayList<?> arrayList, Class<?> cls, String str, boolean z) {
        int size = arrayList.size();
        if (z) {
            cls = PRIMITIVE_TYPES.get(cls);
        }
        if (cls != null) {
            Object objNewInstance = Array.newInstance(cls, size);
            for (int i2 = 0; i2 < size; i2++) {
                Array.set(objNewInstance, i2, arrayList.get(i2));
            }
            this.state.put(str, objNewInstance);
        }
    }

    @Keep
    public Class<?> createPrimitiveClass(String str) {
        str.getClass();
        switch (str) {
            case "b":
                return Boolean.TYPE;
            case "c":
                return Character.TYPE;
            case "d":
                return Double.TYPE;
            case "f":
                return Float.TYPE;
            case "i":
                return Integer.TYPE;
            case "l":
                return Long.TYPE;
            case "s":
                return Short.TYPE;
            case "v":
                return Void.TYPE;
            case "by":
                return Byte.TYPE;
            default:
                return null;
        }
    }

    public void dismissPopUp() {
        ExecutorManager.runOnMainThread(new w(this, 0));
    }

    public float dpToPx(float f2) {
        return f2 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? Math.round(f2 * this.dynamicUI.getAppContext().getResources().getDisplayMetrics().density) : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
    }

    public Pair<String, ObjectAnimator> findAnimationById(String str) {
        String strK = defpackage.w.k("M_anim_", str);
        if (this.state.containsKey(strK)) {
            return (Pair) this.state.get(strK);
        }
        return null;
    }

    public Method findMethodWithCmd(Cmd cmd) {
        Method methodTryMultiAgrumentDeepMatch;
        if (this.functionCache.containsKey(cmd)) {
            return this.functionCache.get(cmd);
        }
        try {
            methodTryMultiAgrumentDeepMatch = tryExactMatch(cmd.clazz, cmd.functionName, cmd.args);
        } catch (NoSuchMethodException unused) {
            methodTryMultiAgrumentDeepMatch = (cmd.args == null || cmd.args.length != 1) ? tryMultiAgrumentDeepMatch(cmd.clazz, cmd.functionName, cmd.args) : trySingleArgumentDeepMatch(cmd.clazz, cmd.functionName, cmd.args[0]);
        }
        this.functionCache.put(cmd, methodTryMultiAgrumentDeepMatch);
        return methodTryMultiAgrumentDeepMatch;
    }

    public Class<?> getClassName(String str) {
        str.getClass();
        switch (str) {
            case "in.juspay.mystique.BottomSheetLayout":
                return BottomSheetLayout.class;
            case "in.juspay.mystique.SwypeLayout":
                return SwypeLayout.class;
            case "in.juspay.mystique.SwypeScroll":
                return SwypeScroll.class;
            case "in.juspay.mystique.AccordionLayout":
                return AccordionLayout.class;
            default:
                return Class.forName(str);
        }
    }

    public DynamicUI getDUI() {
        return this.dynamicUI;
    }

    public String getErrorDetails() {
        return this.currViewId + " - " + this.currView + "-" + this.fileOrigin + " - " + this.lastCommand;
    }

    @NonNull
    public HashMap<String, Object> getState() {
        return this.state;
    }

    public <T> T getStateValFromKey(String str) {
        return (T) this.state.get(str);
    }

    public boolean getUseAppContext() {
        return this.useAppContext;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <Any> Any getValueNew(String str, String str2) {
        str.getClass();
        switch (str) {
            case "strget":
                return (Any) (this.state.get(str2) + "");
            case "b":
                return (Any) Boolean.valueOf(Boolean.parseBoolean(str2));
            case "f":
                return (Any) Float.valueOf(Float.parseFloat(str2));
            case "i":
                return (Any) Integer.valueOf(Integer.parseInt(str2));
            case "l":
                return (Any) Long.valueOf(Long.parseLong(str2));
            case "dp":
                return (Any) Integer.valueOf(dpToPx(Integer.parseInt(str2)));
            case "sp":
                return (Any) Float.valueOf(Float.parseFloat(str2) * this.dynamicUI.getAppContext().getResources().getDisplayMetrics().scaledDensity);
            case "apm":
                return (Any) this.dynamicUI.getApplicationManager();
            case "ctx":
                return (this.dynamicUI.getActivity() == null || this.useAppContext) ? (Any) this.dynamicUI.getAppContext() : (Any) this.dynamicUI.getActivity();
            case "dpf":
                return (Any) Float.valueOf(dpToPx(Float.parseFloat(str2)));
            case "get":
                return (Any) this.state.get(str2);
            case "infl":
                return this;
            case "null":
                return null;
            default:
                return str2;
        }
    }

    public void handleAnimation(Object obj, JSONArray jSONArray) {
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            JSONObject jSONObject = jSONArray.getJSONObject(i2);
            JSONArray jSONArray2 = new JSONArray(jSONObject.getString("props"));
            String string = jSONObject.has("id") ? jSONObject.getString("id") : "";
            String string2 = jSONObject.has("onEnd") ? jSONObject.getString("onEnd") : "";
            PropertyValuesHolder[] propertyValuesHolderArr = new PropertyValuesHolder[jSONArray2.length()];
            for (int i3 = 0; i3 < jSONArray2.length(); i3++) {
                JSONObject jSONObject2 = jSONArray2.getJSONObject(i3);
                propertyValuesHolderArr[i3] = PropertyValuesHolder.ofFloat(jSONObject2.getString("prop"), (float) jSONObject2.getDouble(com.google.firebase.messaging.Constants.MessagePayloadKeys.FROM), (float) jSONObject2.getDouble("to"));
            }
            final ObjectAnimator animator = getAnimator(obj, propertyValuesHolderArr, jSONObject);
            Pair pair = new Pair(Integer.valueOf(((View) obj).getId()), animator);
            this.state.put("M_anim_" + string, pair);
            if (jSONObject.has("onEnd")) {
                final String strK = defpackage.w.k("M_anim_", string2);
                animator.addListener(new Animator.AnimatorListener() { // from class: in.juspay.hypersdk.core.InflateView.6
                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationCancel(@NonNull Animator animator2) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(@NonNull Animator animator2) {
                        ObjectAnimator objectAnimator;
                        if (!InflateView.this.state.containsKey(strK) || (objectAnimator = (ObjectAnimator) ((Pair) InflateView.this.state.get(strK)).second) == null || objectAnimator == animator) {
                            return;
                        }
                        objectAnimator.start();
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationRepeat(@NonNull Animator animator2) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationStart(@NonNull Animator animator2) {
                    }
                });
            }
        }
    }

    public boolean matchTypes(Class<?>[] clsArr, Class<?>[] clsArr2) {
        Class<?> cls;
        for (int i2 = 0; i2 < clsArr.length; i2++) {
            if (clsArr2[i2] != null && (cls = clsArr[i2]) != null && ((!cls.equals(Object.class) || clsArr2[i2].isPrimitive()) && !clsArr[i2].equals(clsArr2[i2]))) {
                if (clsArr[i2].isPrimitive() && !clsArr2[i2].isArray()) {
                    try {
                        Class cls2 = (Class) clsArr2[i2].getField("TYPE").get(null);
                        if (cls2 != null && !cls2.equals(clsArr[i2])) {
                            return false;
                        }
                    } catch (NoSuchFieldException unused) {
                        return false;
                    } catch (Exception unused2) {
                        return true;
                    }
                } else if (clsArr[i2].equals(ClassLoader.class)) {
                    if (clsArr2[i2].getName().equals("dalvik.system.PathClassLoader")) {
                        return true;
                    }
                } else if (!clsArr[i2].equals(clsArr2[i2]) && !clsArr[i2].isAssignableFrom(clsArr2[i2])) {
                    return false;
                }
            }
        }
        return true;
    }

    public Object parseAndRunPipe(Object obj, String str, boolean z) throws IllegalAccessException, NoSuchFieldException, InvocationTargetException {
        Object objRunCommand = null;
        for (String str2 : COMMAND_SPLIT.split(str)) {
            if (!str2.equals("")) {
                if (indexOf(str2, SETTER_EQUALS, 0) != -1) {
                    String[] strArrSubstr = substr(str2, SETTER_EQUALS);
                    String str3 = substr(strArrSubstr[0], "_")[1];
                    Object objRunCommand2 = runCommand(obj, objRunCommand, strArrSubstr[1], z);
                    this.state.put(str3, objRunCommand2);
                    this.dynamicUI.getLogger().d(LOG_TAG, "setting " + str3 + " to " + objRunCommand2);
                } else {
                    objRunCommand = runCommand(obj, objRunCommand, str2, z);
                }
            }
        }
        return obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v50 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r6v3 */
    public void parseKeys(String str, JSONObject jSONObject, Object obj, boolean z) {
        int i2;
        int i3;
        String str2;
        try {
            if ("inlineAnimation".equals(str) && !Thread.currentThread().getName().equals("PreRenderThread")) {
                this.animationHolder.applyAnimation(obj, new JSONArray(jSONObject.getString(str)), jSONObject);
                return;
            }
            if ("lottieAnimation".equals(str)) {
                LottieAnimation lottieAnimation = this.lottieAnimation;
                if (lottieAnimation != null) {
                    lottieAnimation.applyAnimation(obj, new JSONArray(jSONObject.getString(str)));
                    return;
                }
                return;
            }
            if ("listItem".equals(str) && jSONObject.has("listData")) {
                if (this.dynamicUI.getActivity() == null) {
                    this.dynamicUI.getLogger().e("Missing Activity", "listData, it is not  activity, it is applicationContext");
                    return;
                }
                if (obj instanceof ListView) {
                    ListView listView = (ListView) obj;
                    listView.setDivider(null);
                    Renderer renderer = this.dynamicUI.getAndroidInterface().getRenderer();
                    JSONObject jSONObject2 = new JSONObject(jSONObject.getString("listItem"));
                    listView.setAdapter((ListAdapter) new in.juspay.hypersdk.mystique.ListAdapter(this.dynamicUI.getActivity(), renderer, jSONObject2.getJSONObject("itemView"), jSONObject2.getJSONArray("holderViews"), new JSONArray(jSONObject.getString("listData")), this.duiCallback));
                    return;
                }
                return;
            }
            if ("listData".equals(str)) {
                if (obj instanceof ListView) {
                    ListView listView2 = (ListView) obj;
                    JSONArray jSONArray = new JSONArray(jSONObject.getString("listData"));
                    if (listView2.getAdapter() instanceof in.juspay.hypersdk.mystique.ListAdapter) {
                        in.juspay.hypersdk.mystique.ListAdapter listAdapter = (in.juspay.hypersdk.mystique.ListAdapter) listView2.getAdapter();
                        listAdapter.updateRowData(jSONArray);
                        listAdapter.notifyDataSetChanged();
                        return;
                    }
                    return;
                }
                return;
            }
            boolean zEquals = str.equals("pattern");
            String str3 = FUNCTION_ARG_SPLIT;
            if (zEquals) {
                final int i4 = 0;
                Method method = obj.getClass().getMethod("setFilters", InputFilter[].class);
                String[] strArrSplit = jSONObject.getString("pattern").split(FUNCTION_ARG_SPLIT);
                final String str4 = strArrSplit[0];
                method.invoke(obj, new InputFilter[]{new InputFilter() { // from class: in.juspay.hypersdk.core.x
                    @Override // android.text.InputFilter
                    public final CharSequence filter(CharSequence charSequence, int i5, int i6, Spanned spanned, int i7, int i8) {
                        switch (i4) {
                            case 0:
                                return InflateView.lambda$parseKeys$0(str4, charSequence, i5, i6, spanned, i7, i8);
                            default:
                                return InflateView.lambda$parseKeys$1(str4, charSequence, i5, i6, spanned, i7, i8);
                        }
                    }
                }, new InputFilter.LengthFilter(strArrSplit.length == 1 ? 10000 : Integer.parseInt(strArrSplit[1].trim()))});
            }
            if (str.equals("inputFilter")) {
                Method method2 = obj.getClass().getMethod("setFilters", InputFilter[].class);
                final String string = jSONObject.getString("inputFilter");
                final int i5 = 1;
                method2.invoke(obj, new InputFilter[]{new InputFilter() { // from class: in.juspay.hypersdk.core.x
                    @Override // android.text.InputFilter
                    public final CharSequence filter(CharSequence charSequence, int i6, int i7, Spanned spanned, int i8, int i9) {
                        switch (i5) {
                            case 0:
                                return InflateView.lambda$parseKeys$0(string, charSequence, i6, i7, spanned, i8, i9);
                            default:
                                return InflateView.lambda$parseKeys$1(string, charSequence, i6, i7, spanned, i8, i9);
                        }
                    }
                }});
            }
            if (str.equals("onKeyUp")) {
                final String string2 = jSONObject.getString("onKeyUp");
                obj.getClass().getMethod("setOnKeyListener", View.OnKeyListener.class).invoke(obj, new View.OnKeyListener() { // from class: in.juspay.hypersdk.core.a0
                    @Override // android.view.View.OnKeyListener
                    public final boolean onKey(View view, int i6, KeyEvent keyEvent) {
                        return this.f27558a.lambda$parseKeys$2(string2, view, i6, keyEvent);
                    }
                });
            }
            if (str.equals("onLongPress")) {
                final String string3 = jSONObject.getString("onLongPress");
                obj.getClass().getMethod("setOnLongClickListener", View.OnLongClickListener.class).invoke(obj, new View.OnLongClickListener() { // from class: in.juspay.hypersdk.core.b0
                    @Override // android.view.View.OnLongClickListener
                    public final boolean onLongClick(View view) {
                        return this.f27564a.lambda$parseKeys$3(string3, view);
                    }
                });
            }
            if (str.equals("source") && (obj instanceof TextureView)) {
                Context appContext = this.dynamicUI.getAppContext();
                String packageName = appContext.getPackageName();
                ((TextureView) obj).setSurfaceTextureListener(new AnonymousClass2(new MediaPlayer(), appContext, Uri.parse("android.resource://" + packageName + "/raw/" + appContext.getResources().getIdentifier(jSONObject.getString("source"), "raw", packageName)), jSONObject));
            }
            if (str.equals("isViewVisible")) {
                final String string4 = jSONObject.getString("isViewVisible");
                if (obj instanceof View) {
                    final View view = (View) obj;
                    final boolean[] zArr = {false};
                    view.getViewTreeObserver().addOnScrollChangedListener(new ViewTreeObserver.OnScrollChangedListener() { // from class: in.juspay.hypersdk.core.c0
                        @Override // android.view.ViewTreeObserver.OnScrollChangedListener
                        public final void onScrollChanged() {
                            this.f27569a.lambda$parseKeys$4(view, zArr, string4);
                        }
                    });
                }
            }
            if (str.equals("onClick")) {
                final String string5 = jSONObject.getString("onClick");
                obj.getClass().getMethod("setOnClickListener", View.OnClickListener.class).invoke(obj, new View.OnClickListener() { // from class: in.juspay.hypersdk.core.d0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        this.f27576a.lambda$parseKeys$5(string5, view2);
                    }
                });
            }
            if (str.equals("linkClickedOnHTMLText")) {
                String string6 = jSONObject.getString("linkClickedOnHTMLText");
                if (obj instanceof TextView) {
                    ((TextView) obj).setMovementMethod(new CustomLinkMovementMethod(new t(this, string6)));
                }
            }
            if (str.equals(r21)) {
                try {
                    String string7 = jSONObject.getString("onScroll");
                    if (obj instanceof ListView) {
                        OnScroll onScroll = ((ListView) obj).getTag() instanceof OnScroll ? (OnScroll) ((ListView) obj).getTag() : new OnScroll(this.duiCallback);
                        onScroll.setScrollCallback(string7);
                        ((ListView) obj).setOnScrollListener(onScroll);
                        ((ListView) obj).setTag(onScroll);
                    }
                } catch (Exception e2) {
                    System.out.println("Exception occured in onScroll:" + e2);
                }
            }
            if (str.equals("onScrollStateChange")) {
                try {
                    String string8 = jSONObject.getString("onScrollStateChange");
                    if (obj instanceof ListView) {
                        OnScroll onScroll2 = ((ListView) obj).getTag() instanceof OnScroll ? (OnScroll) ((ListView) obj).getTag() : new OnScroll(this.duiCallback);
                        onScroll2.setScrollChangeCallback(string8);
                        ((ListView) obj).setOnScrollListener(onScroll2);
                        ((ListView) obj).setTag(onScroll2);
                    }
                } catch (Exception e3) {
                    System.out.println("Exception occured in onScrollStateChange :" + e3);
                }
            }
            if (str.equals("onRefresh")) {
                try {
                    obj.getClass().getMethod("setOnRefreshListener", androidx.swiperefreshlayout.widget.l.class).invoke(obj, new t(this, jSONObject.getString("onRefresh")));
                } catch (Exception e4) {
                    System.out.println("Exception occured  :" + e4);
                }
            }
            if (str.equals(r24)) {
                if (!(obj instanceof ListView)) {
                    return;
                }
                final String string9 = jSONObject.getString("onItemClick");
                ((ListView) obj).setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: in.juspay.hypersdk.core.u
                    @Override // android.widget.AdapterView.OnItemClickListener
                    public final void onItemClick(AdapterView adapterView, View view2, int i6, long j2) {
                        this.f27686a.lambda$parseKeys$8(string9, adapterView, view2, i6, j2);
                    }
                });
            }
            if (str.equals("onChange")) {
                if (jSONObject.has(in.swiggy.android.tejas.oldapi.models.order.t.TYPE_SEPARATOR)) {
                    separatorTextChange(jSONObject, obj);
                } else {
                    normalTextChange(jSONObject, obj);
                }
            }
            if (str.equals(r23)) {
                Method method3 = obj.getClass().getMethod("setOnFocusChangeListener", View.OnFocusChangeListener.class);
                final String string10 = jSONObject.getString("onFocus");
                method3.invoke(obj, new View.OnFocusChangeListener() { // from class: in.juspay.hypersdk.core.v
                    @Override // android.view.View.OnFocusChangeListener
                    public final void onFocusChange(View view2, boolean z2) {
                        this.f27687a.lambda$parseKeys$9(string10, view2, z2);
                    }
                });
            }
            if (str.equals(r22)) {
                final String string11 = jSONObject.getString("onTouch");
                obj.getClass().getMethod("setOnTouchListener", View.OnTouchListener.class).invoke(obj, new View.OnTouchListener() { // from class: in.juspay.hypersdk.core.InflateView.3
                    @Override // android.view.View.OnTouchListener
                    @SuppressLint({"ClickableViewAccessibility"})
                    public boolean onTouch(View view2, MotionEvent motionEvent) {
                        InflateView.this.dynamicUI.addJsToWebView("window.callUICallback('" + string11 + "','" + motionEvent.getX() + "','" + motionEvent.getY() + "');");
                        return false;
                    }
                });
            }
            if (str.equals("onDateChange")) {
                final String string12 = jSONObject.getString("onDateChange");
                obj.getClass().getMethod("setOnDateChangeListener", CalendarView.OnDateChangeListener.class).invoke(obj, new CalendarView.OnDateChangeListener() { // from class: in.juspay.hypersdk.core.y
                    @Override // android.widget.CalendarView.OnDateChangeListener
                    public final void onSelectedDayChange(CalendarView calendarView, int i6, int i7, int i8) {
                        this.f27690a.lambda$parseKeys$10(string12, calendarView, i6, i7, i8);
                    }
                });
            }
            if (str.equals("onSwipe")) {
                final String string13 = jSONObject.getString("onSwipe");
                obj.getClass().getMethod("setOnTouchListener", View.OnTouchListener.class).invoke(obj, new View.OnTouchListener() { // from class: in.juspay.hypersdk.core.InflateView.4
                    @Override // android.view.View.OnTouchListener
                    @SuppressLint({"ClickableViewAccessibility"})
                    public boolean onTouch(View view2, MotionEvent motionEvent) {
                        String str5;
                        int action = motionEvent.getAction();
                        if (action != 0) {
                            if (action == 1) {
                                InflateView.this.swipeEndX = motionEvent.getX();
                                InflateView.this.swipeEndY = motionEvent.getY();
                                float degrees = (float) Math.toDegrees(Math.atan2(InflateView.this.swipeEndY - InflateView.this.swipeStartY, InflateView.this.swipeEndX - InflateView.this.swipeStartX));
                                if (degrees < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                                    degrees += 360.0f;
                                }
                                if ((degrees < 45.0f || degrees > 135.0f) && (degrees < 225.0f || degrees > 315.0f)) {
                                    if (InflateView.this.swipeEndX - InflateView.this.swipeStartX > 100.0f) {
                                        str5 = "1";
                                    } else if (InflateView.this.swipeStartX - InflateView.this.swipeEndX > 100.0f) {
                                        str5 = "-1";
                                    }
                                } else if (InflateView.this.swipeEndY - InflateView.this.swipeStartY > 100.0f) {
                                    str5 = APIConstants.AUTH_OUTSIDE_PAYU;
                                } else if (InflateView.this.swipeStartY - InflateView.this.swipeEndY > 100.0f) {
                                    str5 = "-2";
                                }
                            }
                            InflateView.this.dynamicUI.addJsToWebView(androidx.camera.camera2.internal.l.w(new StringBuilder("window.callUICallback('"), string13, "','", str5, "');"));
                            return true;
                        }
                        InflateView.this.swipeStartX = motionEvent.getX();
                        InflateView.this.swipeStartY = motionEvent.getY();
                        str5 = "0";
                        InflateView.this.dynamicUI.addJsToWebView(androidx.camera.camera2.internal.l.w(new StringBuilder("window.callUICallback('"), string13, "','", str5, "');"));
                        return true;
                    }
                });
            }
            if (!str.equals("popupMenu")) {
                i2 = 0;
                i3 = 1;
            } else {
                if (this.dynamicUI.getActivity() == null) {
                    this.dynamicUI.getLogger().e("Missing Activity", "popupMenu, it is not  activity, it is applicationContext");
                    return;
                }
                String[] strArrSplit2 = jSONObject.getString("popupMenu").split(FUNCTION_ARG_SPLIT_ESCAPE.toString());
                String string14 = jSONObject.getString("onMenuItemClick");
                this.popUpMenu = new PopupMenu(this.dynamicUI.getActivity(), (View) obj);
                int i6 = 0;
                while (i6 < strArrSplit2.length) {
                    if (strArrSplit2[i6].contains("\\")) {
                        str2 = str3;
                        if (strArrSplit2[i6].contains(str2)) {
                            strArrSplit2[i6] = strArrSplit2[i6].replace("\\\\,", str2);
                        }
                    } else {
                        str2 = str3;
                    }
                    this.popUpMenu.getMenu().add(0, i6, 0, strArrSplit2[i6]);
                    i6++;
                    str3 = str2;
                }
                i2 = 0;
                i3 = 1;
                this.popUpMenu.setOnMenuItemClickListener(new k(string14, i3, this));
                final PopupMenu popupMenu = this.popUpMenu;
                ((View) obj).setOnClickListener(new View.OnClickListener() { // from class: in.juspay.hypersdk.core.z
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        popupMenu.show();
                    }
                });
            }
            if (str.equals("onSeekBarChanged")) {
                final String string15 = jSONObject.getString("onSeekBarChanged");
                obj.getClass().getMethod("setOnSeekBarChangeListener", SeekBar.OnSeekBarChangeListener.class).invoke(obj, new SeekBar.OnSeekBarChangeListener() { // from class: in.juspay.hypersdk.core.InflateView.5
                    @Override // android.widget.SeekBar.OnSeekBarChangeListener
                    public void onProgressChanged(SeekBar seekBar, int i7, boolean z2) {
                        StringBuilder sb = new StringBuilder("window.callUICallback('");
                        androidx.compose.ui.unit.a.y(sb, string15, "', 'PROGRESS_CHANGED', '", i7, "','");
                        InflateView.this.dynamicUI.addJsToWebView(defpackage.w.q(sb, z2, "');"));
                    }

                    @Override // android.widget.SeekBar.OnSeekBarChangeListener
                    public void onStartTrackingTouch(SeekBar seekBar) {
                        InflateView.this.dynamicUI.addJsToWebView(androidx.camera.camera2.internal.l.v(new StringBuilder("window.callUICallback('"), string15, "', 'START_TRACKING_TOUCH');"));
                    }

                    @Override // android.widget.SeekBar.OnSeekBarChangeListener
                    public void onStopTrackingTouch(SeekBar seekBar) {
                        InflateView.this.dynamicUI.addJsToWebView(androidx.camera.camera2.internal.l.v(new StringBuilder("window.callUICallback('"), string15, "', 'STOP_TRACKING_TOUCH');"));
                    }
                });
            }
            Object andRunPipe = str.equals("runInUI") ? parseAndRunPipe(obj, jSONObject.getString(str), z) : obj;
            if ("onStateChanged".equals(str) && (andRunPipe instanceof BottomSheetLayout)) {
                ((BottomSheetLayout) andRunPipe).setStateChangeCallback(this.duiCallback, jSONObject.getString(str));
            }
            if ("onSlide".equals(str) && (andRunPipe instanceof BottomSheetLayout)) {
                ((BottomSheetLayout) andRunPipe).setSlideCallback(this.duiCallback, jSONObject.getString(str));
            }
            if (str.equals("animation")) {
                handleAnimation(andRunPipe, new JSONArray(jSONObject.getString("animation")));
            }
            if (str.equals("afterRender")) {
                this.dynamicUI.addJsToWebView("javascript:window.callUICallback('" + jSONObject.getString("afterRender") + "', '" + jSONObject.getString("id") + "');");
            }
            if (str.equals("feedback")) {
                this.dynamicUI.addJsToWebView("javascript:window.callUICallback('" + jSONObject.getString("feedback") + "', '" + jSONObject.getString("id") + "', 'feedback');");
            }
            if (str.equals("secureEdit") && (andRunPipe instanceof EditText)) {
                JSONArray jSONArray2 = new JSONArray(jSONObject.getString("secureEdit"));
                int i7 = i2;
                boolean z2 = i7 == true ? 1 : 0;
                boolean z3 = z2 ? 1 : 0;
                boolean z4 = z3 ? 1 : 0;
                boolean z5 = i7;
                boolean z6 = z2;
                boolean z7 = z3;
                while (i2 < jSONArray2.length()) {
                    String string16 = jSONArray2.get(i2).toString();
                    int iHashCode = string16.hashCode();
                    if (iHashCode != 98882) {
                        if (iHashCode != 3059573) {
                            if (iHashCode != 106438291) {
                                if (iHashCode == 109400031 && string16.equals(FirebaseAnalytics.Event.SHARE)) {
                                    z7 = i3;
                                }
                            } else if (string16.equals("paste")) {
                                z4 = i3;
                            }
                        } else if (string16.equals("copy")) {
                            z5 = i3;
                        }
                    } else if (string16.equals("cut")) {
                        z6 = i3;
                    }
                    i2++;
                    z5 = z5;
                    z6 = z6;
                    z7 = z7;
                    z4 = z4;
                }
                ((EditText) andRunPipe).setCustomSelectionActionModeCallback(new SecureActionCallback(z5, z6, z7, z4));
            }
        } catch (Exception e5) {
            this.dynamicUI.getErrorCallback().onException("WARNING", " excep: fn__parseKeys  - " + getErrorDetails(), e5);
        }
    }

    public void putInState(String str, Object obj) {
        this.state.put(str, obj);
    }

    @Keep
    public File readSplitAsFile(String str) {
        return this.dynamicUI.getApplicationManager().readSplitAsFile(str);
    }

    @Keep
    public BufferedInputStream readSplitAsStream(String str) {
        return this.dynamicUI.getApplicationManager().readSplitAsStream(str);
    }

    public void resetState() {
        this.state = new HashMap<>();
    }

    public void setCurrView(String str) {
        this.currView = str;
    }

    public void setCurrViewId(String str) {
        this.currViewId = str;
    }

    public void setFileOrigin(String str) {
        this.fileOrigin = str;
    }

    public void setUseAppContext(boolean z) {
        this.useAppContext = z;
    }

    public int dpToPx(int i2) {
        if (i2 > 0) {
            return Math.round(i2 * this.dynamicUI.getAppContext().getResources().getDisplayMetrics().density);
        }
        return 0;
    }
}
