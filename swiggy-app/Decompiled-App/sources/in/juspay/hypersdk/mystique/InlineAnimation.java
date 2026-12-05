package in.juspay.hypersdk.mystique;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.util.Property;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.BounceInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import android.view.animation.PathInterpolator;
import androidx.annotation.NonNull;
import in.juspay.hypersdk.core.DuiCallback;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
class InlineAnimation {
    private static final String DELAY = "delay";
    private static final String DURATION = "duration";
    private static final String FROM_ALPHA = "fromAlpha";
    private static final String FROM_ROTATION = "fromRotation";
    private static final String FROM_ROTATION_X = "fromRotationX";
    private static final String FROM_ROTATION_Y = "fromRotationY";
    private static final String FROM_SCALE_X = "fromScaleX";
    private static final String FROM_SCALE_Y = "fromScaleY";
    private static final String FROM_X = "fromX";
    private static final String FROM_Y = "fromY";
    private static final String INTERPOLATOR = "interpolator";
    private static final String NAME = "name";
    private static final String REPEAT_COUNT = "repeatCount";
    private static final String REPEAT_MODE = "repeatMode";
    private static final String TAG = "tag";
    private static final String TO_ALPHA = "toAlpha";
    private static final String TO_ROTATION = "toRotation";
    private static final String TO_ROTATION_X = "toRotationX";
    private static final String TO_ROTATION_Y = "toRotationY";
    private static final String TO_SCALE_X = "toScaleX";
    private static final String TO_SCALE_Y = "toScaleY";
    private static final String TO_X = "toX";
    private static final String TO_Y = "toY";
    private ObjectAnimator animator;
    private final WeakHashMap<View, CallbackHolder> callbackHashMap;
    private final float density;
    private final DuiCallback duiCallback;
    private ArrayList<PropertyValuesHolder> holders = new ArrayList<>();
    private JSONObject newProperties;
    private JSONObject properties;
    private final WeakReference<View> viewRef;

    public InlineAnimation(JSONObject jSONObject, View view, DuiCallback duiCallback, float f2, WeakHashMap<View, CallbackHolder> weakHashMap) {
        this.density = f2;
        this.callbackHashMap = weakHashMap;
        this.duiCallback = duiCallback;
        this.viewRef = new WeakReference<>(view);
        this.properties = jSONObject;
    }

    private void createAnimator() {
        if (this.viewRef.get() == null) {
            return;
        }
        View view = this.viewRef.get();
        this.holders = new ArrayList<>();
        ObjectAnimator objectAnimator = new ObjectAnimator();
        this.animator = objectAnimator;
        objectAnimator.setTarget(view);
        this.animator.setInterpolator(getInterpolator());
        this.animator.setDuration((int) getFloat(this.properties, DURATION, b.DEFAULT_ASPECT_RATIO, 1.0f));
        this.animator.setStartDelay((int) getFloat(this.properties, DELAY, b.DEFAULT_ASPECT_RATIO, 1.0f));
        this.animator.setRepeatCount((int) getFloat(this.properties, REPEAT_COUNT, b.DEFAULT_ASPECT_RATIO, 1.0f));
        if (this.properties.has(REPEAT_MODE)) {
            this.animator.setRepeatMode("reverse".equals(getString(this.properties, REPEAT_MODE, null)) ? 2 : 1);
        }
        createPropertyHolder(View.ALPHA, view.getAlpha(), FROM_ALPHA, TO_ALPHA);
        createPropertyHolder(View.ROTATION, view.getRotation(), FROM_ROTATION, TO_ROTATION);
        createPropertyHolder(View.ROTATION_X, view.getRotationX(), FROM_ROTATION_X, TO_ROTATION_X);
        createPropertyHolder(View.ROTATION_Y, view.getRotationY(), FROM_ROTATION_Y, TO_ROTATION_Y);
        createPropertyHolder(View.SCALE_X, view.getScaleX(), FROM_SCALE_X, TO_SCALE_X);
        createPropertyHolder(View.SCALE_Y, view.getScaleY(), FROM_SCALE_Y, TO_SCALE_Y);
        createPropertyHolder(View.TRANSLATION_X, view.getTranslationX(), FROM_X, TO_X);
        createPropertyHolder(View.TRANSLATION_Y, view.getTranslationY(), FROM_Y, TO_Y);
        PropertyValuesHolder[] propertyValuesHolderArr = new PropertyValuesHolder[this.holders.size()];
        for (int i2 = 0; i2 < this.holders.size(); i2++) {
            propertyValuesHolderArr[i2] = this.holders.get(i2);
        }
        this.animator.setValues(propertyValuesHolderArr);
    }

    private void createPropertyHolder(Property<View, Float> property, float f2, String... strArr) {
        if (hasOneKeyAtleast(this.properties, strArr)) {
            float f3 = (property == View.TRANSLATION_Y || property == View.TRANSLATION_X) ? this.density : 1.0f;
            float[] fArr = new float[strArr.length];
            for (int i2 = 0; i2 < strArr.length; i2++) {
                fArr[i2] = getFloat(this.properties, strArr[i2], f2, f3);
            }
            this.holders.add(PropertyValuesHolder.ofFloat(property, fArr));
        }
    }

    private float getFloat(JSONObject jSONObject, String str, float f2, float f3) {
        try {
            return (float) (((double) f3) * jSONObject.getDouble(str));
        } catch (JSONException unused) {
            return f2;
        }
    }

    private Interpolator getInterpolator() {
        String string = getString(this.properties, INTERPOLATOR, "linear");
        string.getClass();
        switch (string) {
            case "easeout":
                return new DecelerateInterpolator();
            case "bounce":
                return new BounceInterpolator();
            case "easein":
                return new AccelerateInterpolator();
            case "easeinout":
                return new AccelerateDecelerateInterpolator();
            default:
                if (!string.contains(",")) {
                    return new LinearInterpolator();
                }
                String[] strArrSplit = string.split(",");
                float[] fArr = new float[4];
                fArr[0] = 0.0f;
                fArr[1] = 0.0f;
                fArr[2] = 0.0f;
                fArr[3] = 0.0f;
                for (int i2 = 0; i2 < strArrSplit.length; i2++) {
                    fArr[i2] = Float.parseFloat(strArrSplit[i2]);
                }
                return new PathInterpolator(fArr[0], fArr[1], fArr[2], fArr[3]);
        }
    }

    private ArrayList<String> getJSONKeys(JSONObject jSONObject) {
        Iterator<String> itKeys = jSONObject.keys();
        ArrayList<String> arrayList = new ArrayList<>();
        while (itKeys.hasNext()) {
            arrayList.add(itKeys.next());
        }
        return arrayList;
    }

    private String getString(JSONObject jSONObject, String str, String str2) {
        try {
            return jSONObject.getString(str);
        } catch (JSONException unused) {
            return str2;
        }
    }

    private boolean hasOneKeyAtleast(JSONObject jSONObject, String... strArr) {
        for (String str : strArr) {
            if (jSONObject.has(str)) {
                return true;
            }
        }
        return false;
    }

    private boolean isSame(JSONObject jSONObject) {
        ArrayList<String> jSONKeys = getJSONKeys(this.properties);
        for (String str : getJSONKeys(jSONObject)) {
            if (!jSONKeys.contains(str) || !getString(this.properties, str, "").equals(getString(jSONObject, str, null))) {
                return false;
            }
            jSONKeys.remove(str);
        }
        return jSONKeys.size() == 0;
    }

    private void resetAnimation() {
        resetProperty(View.ALPHA, 1.0f, FROM_ALPHA, TO_ALPHA);
        resetProperty(View.ROTATION, b.DEFAULT_ASPECT_RATIO, FROM_ROTATION, TO_ROTATION);
        resetProperty(View.ROTATION_X, b.DEFAULT_ASPECT_RATIO, FROM_ROTATION_X, TO_ROTATION_X);
        resetProperty(View.ROTATION_Y, b.DEFAULT_ASPECT_RATIO, FROM_ROTATION_Y, TO_ROTATION_Y);
        resetProperty(View.SCALE_X, 1.0f, FROM_SCALE_X, TO_SCALE_X);
        resetProperty(View.SCALE_Y, 1.0f, FROM_SCALE_Y, TO_SCALE_Y);
        resetProperty(View.TRANSLATION_X, b.DEFAULT_ASPECT_RATIO, FROM_X, TO_X);
        resetProperty(View.TRANSLATION_Y, b.DEFAULT_ASPECT_RATIO, FROM_Y, TO_Y);
    }

    private void resetProperty(Property<View, Float> property, float f2, String... strArr) {
        if (hasOneKeyAtleast(this.properties, strArr)) {
            JSONObject jSONObject = this.newProperties;
            if (jSONObject == null || !hasOneKeyAtleast(jSONObject, strArr)) {
                property.set(this.viewRef.get(), Float.valueOf(f2));
            }
        }
    }

    private void setEventListeners() {
        final CallbackHolder callbackHolder;
        if (this.duiCallback == null || (callbackHolder = this.callbackHashMap.get(this.viewRef.get())) == null) {
            return;
        }
        if (callbackHolder.getOnEnd() == null && callbackHolder.getOnStart() == null) {
            return;
        }
        this.animator.addListener(new Animator.AnimatorListener() { // from class: in.juspay.hypersdk.mystique.InlineAnimation.1
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(@NonNull Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(@NonNull Animator animator) {
                if (callbackHolder.getOnEnd() != null) {
                    InlineAnimation.this.duiCallback.addJsToWebView("window.callUICallback('" + callbackHolder.getOnEnd() + "','" + InlineAnimation.this.getTag() + "');");
                }
                animator.removeListener(this);
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(@NonNull Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(@NonNull Animator animator) {
                if (callbackHolder.getOnStart() != null) {
                    InlineAnimation.this.duiCallback.addJsToWebView("window.callUICallback('" + callbackHolder.getOnStart() + "','" + InlineAnimation.this.getTag() + "');");
                }
            }
        });
    }

    public String getName() {
        return getString(this.properties, "name", "");
    }

    public String getTag() {
        return getString(this.properties, TAG, "untagged");
    }

    public void remove() {
        stop();
        resetAnimation();
    }

    public void start() {
        createAnimator();
        setEventListeners();
        this.animator.start();
    }

    public void stop() {
        if (this.animator.isRunning()) {
            this.animator.cancel();
        }
    }

    public void update(JSONObject jSONObject, Boolean bool) {
        if (bool.booleanValue() || !isSame(jSONObject)) {
            stop();
            this.newProperties = jSONObject;
            resetAnimation();
            this.newProperties = null;
            this.properties = jSONObject;
            start();
        }
    }
}
