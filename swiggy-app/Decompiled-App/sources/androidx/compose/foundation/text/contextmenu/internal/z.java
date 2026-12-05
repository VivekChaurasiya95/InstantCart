package androidx.compose.foundation.text.contextmenu.internal;

import android.R;
import android.app.Activity;
import android.app.PendingIntent;
import android.app.RemoteAction;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothManager;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Picture;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.location.Location;
import android.location.LocationManager;
import android.media.AudioManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.NetworkRequest;
import android.net.Uri;
import android.net.wifi.WifiConfiguration;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.net.wifi.rtt.WifiRttManager;
import android.os.Build;
import android.os.Environment;
import android.os.LocaleList;
import android.os.StatFs;
import android.provider.Settings;
import android.telephony.SubscriptionInfo;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.text.format.Formatter;
import android.text.style.TypefaceSpan;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.TypedValue;
import android.view.DisplayCutout;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.view.textclassifier.TextClassification;
import android.view.textclassifier.TextClassificationContext;
import android.view.textclassifier.TextClassificationManager;
import android.view.textclassifier.TextClassifier;
import android.webkit.WebSettings;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.compose.foundation.text.selection.SelectedTextType;
import androidx.compose.foundation.text.selection.k0;
import androidx.core.view.x0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.d1;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.google.android.material.card.MaterialCardView;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.newrelic.agent.android.api.common.CarrierType;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.payu.threeDS2.constants.LoggingConstants;
import com.wibmo.threeds2.sdk.pojo.DeviceInfo;
import in.juspay.hyperupi.UPIConstants;
import in.swiggy.android.commonsui.bindingadapters.i0;
import in.swiggy.android.commonsui.bindingadapters.j0;
import in.swiggy.android.commonsui.view.RoundedFrameLayout;
import in.swiggy.android.commonsui.view.fonts.Font;
import in.swiggy.android.deeplinks.processor.EditReceiverDetailsProcessor;
import j$.util.DesugarTimeZone;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collection;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Executor;
import kotlin.collections.b0;
import kotlin.jvm.functions.Function0;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes3.dex */
public abstract class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static TelephonyManager f4652a;
    public static WifiManager b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static BluetoothManager f4653c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static BluetoothAdapter f4654d;

    public static boolean A(TextClassification textClassification) {
        if (textClassification.getIcon() == null && TextUtils.isEmpty(textClassification.getLabel())) {
            return false;
        }
        return (textClassification.getIntent() == null && textClassification.getOnClickListener() == null) ? false : true;
    }

    public static boolean B(NetworkRequest networkRequest, int i2) {
        networkRequest.getClass();
        return networkRequest.hasTransport(i2);
    }

    public static Object C(Context context) {
        InputMethodManager inputMethodManager = (InputMethodManager) context.getSystemService("input_method");
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < inputMethodManager.getEnabledInputMethodList().size(); i2++) {
            arrayList.add(inputMethodManager.getEnabledInputMethodList().get(i2).toString());
        }
        return arrayList.toArray();
    }

    public static final void D(ImageView imageView, String str) {
        imageView.getClass();
        if (TextUtils.isEmpty(str) || ((Context) new WeakReference(imageView.getContext()).get()) == null) {
            return;
        }
        in.swiggy.android.commonsui.glide.e eVar = (in.swiggy.android.commonsui.glide.e) com.bumptech.glide.c.d(imageView.getContext());
        eVar.getClass();
        eVar.B(str).f0(new in.swiggy.android.commonsui.glide.b()).P(imageView);
    }

    public static final void E(ImageView imageView, String str, Function0 function0, Function0 function1) {
        imageView.getClass();
        function0.getClass();
        function1.getClass();
        if (str != null && str.length() != 0) {
            ((in.swiggy.android.commonsui.glide.e) com.bumptech.glide.c.d(imageView.getContext())).B(str).f0(new in.swiggy.android.commonsui.glide.b()).k0(new in.swiggy.android.commonsui.bindingadapters.q(2, function1, function0)).P(imageView);
        } else {
            ((in.swiggy.android.commonsui.glide.e) com.bumptech.glide.c.d(imageView.getContext())).m(imageView);
            function1.invoke();
        }
    }

    public static Object F(Context context) {
        ArrayList arrayList = new ArrayList();
        for (ApplicationInfo applicationInfo : context.getPackageManager().getInstalledApplications(0)) {
            if ((applicationInfo.flags & 1) != 1) {
                arrayList.add(applicationInfo.packageName);
            }
        }
        new JSONArray((Collection) arrayList);
        return arrayList.toArray();
    }

    public static String G(Context context) {
        try {
            return ((Boolean) Class.forName("android.net.wifi.WifiManager").getMethod("isDualBandSupported", null).invoke((WifiManager) context.getApplicationContext().getSystemService("wifi"), null)).booleanValue() ? "1" : "0";
        } catch (ClassNotFoundException e2) {
            e2.toString();
            return "";
        } catch (IllegalAccessException e3) {
            e3.toString();
            return "";
        } catch (NoSuchMethodException e4) {
            e4.toString();
            return "";
        } catch (InvocationTargetException e5) {
            e5.toString();
            return "";
        }
    }

    public static int H(DisplayCutout displayCutout) {
        return displayCutout.getSafeInsetBottom();
    }

    public static int I(DisplayCutout displayCutout) {
        return displayCutout.getSafeInsetLeft();
    }

    public static int J(DisplayCutout displayCutout) {
        return displayCutout.getSafeInsetRight();
    }

    public static int K(DisplayCutout displayCutout) {
        return displayCutout.getSafeInsetTop();
    }

    public static final void L(RecyclerView recyclerView, int i2) {
        recyclerView.getClass();
        d1 layoutManager = recyclerView.getLayoutManager();
        if (layoutManager != null) {
            int iQ = layoutManager.Q();
            if (i2 < 0 || i2 >= iQ || !(recyclerView.getLayoutManager() instanceof LinearLayoutManager)) {
                return;
            }
            d1 layoutManager2 = recyclerView.getLayoutManager();
            layoutManager2.getClass();
            ((LinearLayoutManager) layoutManager2).t1(i2, 0);
        }
    }

    public static final void M(MaterialCardView materialCardView, Float f2, Float f3, Float f4, Float f5, Integer num, Float f6) {
        materialCardView.getClass();
        com.google.android.material.shape.m mVarE = materialCardView.getShapeAppearanceModel().e();
        mVarE.i(f2.floatValue());
        mVarE.k(f3.floatValue());
        mVarE.g(f4.floatValue());
        mVarE.e(f5.floatValue());
        materialCardView.setShapeAppearanceModel(mVarE.a());
        if (num != null) {
            TypedValue typedValue = new TypedValue();
            materialCardView.getContext().getTheme().resolveAttribute(num.intValue(), typedValue, true);
            materialCardView.setStrokeColor(typedValue.resourceId != 0 ? materialCardView.getContext().getColor(typedValue.resourceId) : typedValue.data);
        }
        if (f6 != null) {
            materialCardView.setStrokeWidth((int) f6.floatValue());
        }
    }

    public static final void N(View view, float f2, float f3, float f4, float f5, int i2) {
        view.getClass();
        com.google.android.material.shape.m mVar = new com.google.android.material.shape.m();
        mVar.d(f3);
        mVar.f(f2);
        mVar.j(f4, 0);
        mVar.h(f5);
        com.google.android.material.shape.i iVar = new com.google.android.material.shape.i(mVar.a());
        iVar.l(ColorStateList.valueOf(i2));
        view.setBackground(iVar);
        view.setClipToOutline(true);
    }

    public static final void O(RoundedFrameLayout roundedFrameLayout, float f2, float f3, float f4, float f5) {
        roundedFrameLayout.getClass();
        roundedFrameLayout.f32741a = f5;
        roundedFrameLayout.b = f4;
        roundedFrameLayout.f32742c = f3;
        roundedFrameLayout.f32743d = f2;
        roundedFrameLayout.f32744e = !(f5 == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && f4 == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && f3 == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && f2 == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        roundedFrameLayout.f32745f = true;
        roundedFrameLayout.invalidate();
    }

    public static final void P(AppCompatImageView appCompatImageView, Drawable drawable, int i2) {
        appCompatImageView.getClass();
        if (drawable != null) {
            appCompatImageView.getLayoutParams().width = (int) (i2 * (drawable.getIntrinsicWidth() / drawable.getIntrinsicHeight()));
            appCompatImageView.getLayoutParams().height = i2;
            appCompatImageView.setImageDrawable(drawable);
        }
    }

    public static final void Q(TextView textView, Font font) {
        textView.getClass();
        if (font != null) {
            Context context = textView.getContext();
            context.getClass();
            textView.setTypeface(in.swiggy.android.commonsui.view.fonts.d.b.e(context, font));
        }
    }

    public static final void R(View view, int i2) {
        view.getClass();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = i2;
            view.setLayoutParams(layoutParams);
        }
    }

    public static final void S(View view, int i2) {
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if (marginLayoutParams != null) {
                marginLayoutParams.rightMargin = i2;
            }
        }
    }

    public static final void T(View view, int i2) {
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if (marginLayoutParams != null) {
                marginLayoutParams.leftMargin = i2;
            }
        }
    }

    public static final void U(View view, int i2) {
        view.getClass();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = i2;
            view.setLayoutParams(layoutParams);
        }
    }

    public static final void V(View view, Function0 function0) {
        view.getClass();
        view.setOnTouchListener(new i0(0, function0));
        x0.o(view, new j0(0, function0));
    }

    public static final void W(ShimmerFrameLayout shimmerFrameLayout, boolean z) {
        shimmerFrameLayout.getClass();
        shimmerFrameLayout.post(new androidx.camera.camera2.interop.a(z, shimmerFrameLayout, 4));
    }

    public static final void X(AppCompatImageView appCompatImageView, int i2) {
        appCompatImageView.getClass();
        TypedArray typedArrayObtainStyledAttributes = appCompatImageView.getContext().getTheme().obtainStyledAttributes(new int[]{i2});
        typedArrayObtainStyledAttributes.getClass();
        int color = typedArrayObtainStyledAttributes.getColor(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        appCompatImageView.setImageTintList(ColorStateList.valueOf(color));
    }

    public static boolean Y(ViewConfiguration viewConfiguration) {
        return viewConfiguration.shouldShowMenuShortcutsWhenKeyboardPresent();
    }

    public static LocaleList Z(androidx.compose.ui.text.intl.b bVar) {
        ArrayList arrayList = new ArrayList(b0.q(bVar, 10));
        Iterator it = bVar.f8545a.iterator();
        while (it.hasNext()) {
            arrayList.add(((androidx.compose.ui.text.intl.a) it.next()).f8543a);
        }
        Locale[] localeArr = (Locale[]) arrayList.toArray(new Locale[0]);
        return new LocaleList((Locale[]) Arrays.copyOf(localeArr, localeArr.length));
    }

    public static void a(RemoteAction remoteAction) throws PendingIntent.CanceledException {
        PendingIntent actionIntent = remoteAction.getActionIntent();
        if (Build.VERSION.SDK_INT >= 34) {
            androidx.camera.camera2.internal.compat.params.a.c(actionIntent);
        } else {
            actionIntent.send();
        }
    }

    public static final void a0(View view, int i2, int i3) {
        view.getClass();
        if (Build.VERSION.SDK_INT < 28) {
            return;
        }
        view.setOutlineAmbientShadowColor(i2);
        view.setOutlineSpotShadowColor(i3);
    }

    public static Object b(Context context) {
        ArrayList arrayList = new ArrayList();
        TextUtils.SimpleStringSplitter simpleStringSplitter = new TextUtils.SimpleStringSplitter(':');
        String string = Settings.Secure.getString(context.getContentResolver(), "enabled_accessibility_services");
        if (string != null) {
            simpleStringSplitter.setString(string);
            while (simpleStringSplitter.hasNext()) {
                arrayList.add(simpleStringSplitter.next());
            }
        }
        return arrayList.toArray();
    }

    public static String c(Context context, HashMap map) {
        BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
        if (androidx.compose.ui.graphics.b.a(context, "android.permission.BLUETOOTH_CONNECT") != 0) {
            map.put("A149", "RE03");
            return null;
        }
        Set<BluetoothDevice> bondedDevices = defaultAdapter.getBondedDevices();
        ArrayList arrayList = new ArrayList();
        Iterator<BluetoothDevice> it = bondedDevices.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getName());
        }
        if (arrayList.size() > 0) {
            return arrayList.toString();
        }
        return null;
    }

    public static String d(Context context, HashMap map, WifiManager wifiManager, WifiInfo wifiInfo) {
        if (androidx.compose.ui.graphics.b.a(context, "android.permission.ACCESS_FINE_LOCATION") != 0) {
            map.put("A030", "RE03");
            return "";
        }
        List<WifiConfiguration> configuredNetworks = wifiManager.getConfiguredNetworks();
        for (int i2 = 0; i2 < configuredNetworks.size(); i2++) {
            WifiConfiguration wifiConfiguration = configuredNetworks.get(i2);
            if (wifiConfiguration.networkId == wifiInfo.getNetworkId()) {
                return wifiConfiguration.SSID;
            }
        }
        return "";
    }

    public static void e(HashMap map, HashMap map2) {
        String str;
        BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
        if (defaultAdapter == null) {
            map2.put("A039", "RE02");
            return;
        }
        try {
            Field declaredField = defaultAdapter.getClass().getDeclaredField("mService");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(defaultAdapter);
            str = obj != null ? (String) obj.getClass().getMethod("getAddress", null).invoke(obj, null) : "";
        } catch (IllegalAccessException | NoSuchFieldException | NoSuchMethodException | InvocationTargetException unused) {
        }
        if (str.equals("")) {
            map2.put("A039", "RE03");
        } else {
            map.put("A039", str);
        }
    }

    public static boolean f(Context context, String[] strArr) {
        for (String str : strArr) {
            if (androidx.compose.ui.graphics.b.a(context, str) != 0) {
                return false;
            }
        }
        return true;
    }

    public static void g(Menu menu, int i2, Context context, TextClassification textClassification, int i3) {
        int i4 = 1;
        if (i3 < 0) {
            MenuItem menuItemAdd = menu.add(R.id.textAssist, R.id.textAssist, i2, textClassification.getLabel());
            menuItemAdd.setShowAsAction(2);
            menuItemAdd.setIcon(textClassification.getIcon());
            menuItemAdd.setOnMenuItemClickListener(new e(i4, context, textClassification));
            return;
        }
        int i5 = 0;
        i4 = i3 != 0 ? 0 : 1;
        RemoteAction remoteAction = textClassification.getActions().get(i3);
        MenuItem menuItemAdd2 = menu.add(R.id.textAssist, i4 != 0 ? 16908353 : 0, i2, remoteAction.getTitle());
        menuItemAdd2.setShowAsAction(i4 == 0 ? 0 : 2);
        if (i4 != 0 || remoteAction.shouldShowIcon()) {
            menuItemAdd2.setIcon(remoteAction.getIcon().loadDrawable(context));
        }
        menuItemAdd2.setOnMenuItemClickListener(new y(remoteAction, i5));
    }

    public static final void h(View view, boolean z) {
        view.getClass();
        if (z) {
            view.setOnTouchListener(new in.swiggy.android.a(3));
            return;
        }
        view.setTag(in.swiggy.android.commonsui.ui.j.scale_animator_applied_tag, null);
        view.setStateListAnimator(null);
        view.setOnTouchListener(null);
    }

    public static String i() {
        try {
            for (NetworkInterface networkInterface : Collections.list(NetworkInterface.getNetworkInterfaces())) {
                if (networkInterface.getName().equalsIgnoreCase("wlan0")) {
                    byte[] hardwareAddress = networkInterface.getHardwareAddress();
                    if (hardwareAddress == null) {
                        return "";
                    }
                    StringBuilder sb = new StringBuilder();
                    LogInstrumentation.e("Get MAC address", "getMacAddr: " + sb.toString());
                    for (byte b2 : hardwareAddress) {
                        sb.append(String.format("%02X:", Byte.valueOf(b2)));
                    }
                    if (sb.length() > 0) {
                        sb.deleteCharAt(sb.length() - 1);
                    }
                    return sb.toString().replace(":", "-");
                }
            }
        } catch (Exception e2) {
            LogInstrumentation.e("TAG", "getMacAddr: ", e2);
        }
        return "";
    }

    public static DeviceInfo j(Activity activity) {
        String str;
        String str2;
        Object obj;
        Activity activity2;
        String str3;
        HashMap map;
        String str4;
        Object obj2;
        Object obj3;
        HashMap map2 = new HashMap();
        if (f(activity, new String[]{"android.permission.READ_PHONE_STATE"})) {
            f4652a = (TelephonyManager) activity.getSystemService(EditReceiverDetailsProcessor.KEY_RECEIVER_NUMBER);
        }
        String str5 = "wifi";
        if (f(activity, new String[]{"android.permission.ACCESS_WIFI_STATE"})) {
            WifiManager wifiManager = (WifiManager) activity.getSystemService("wifi");
            b = wifiManager;
            wifiManager.getConnectionInfo();
        }
        if (f(activity, new String[]{"android.permission.BLUETOOTH", "android.permission.BLUETOOTH_CONNECT"})) {
            BluetoothManager bluetoothManager = (BluetoothManager) activity.getSystemService(CarrierType.BLUETOOTH);
            f4653c = bluetoothManager;
            f4654d = bluetoothManager.getAdapter();
        }
        HashMap map3 = new HashMap();
        map2.put("C001", LoggingConstants.THREE_DS_ANDROID);
        map2.put("C002", Build.MANUFACTURER + " " + Build.MODEL);
        try {
            StringBuilder sb = new StringBuilder("Android ");
            Field[] fields = Build.VERSION_CODES.class.getFields();
            int i2 = Build.VERSION.SDK_INT;
            sb.append(fields[i2].getName());
            sb.append(" ");
            sb.append(Build.VERSION.RELEASE);
            sb.append(" API ");
            sb.append(i2);
            map2.put("C003", sb.toString());
        } catch (Exception unused) {
            map3.put("C003", "RE04");
        }
        map2.put("C004", Build.VERSION.RELEASE);
        map2.put("C005", activity.getResources().getConfiguration().getLocales().get(0).toString().replaceAll("_", "-"));
        String str6 = new SimpleDateFormat("Z").format(Calendar.getInstance(DesugarTimeZone.getTimeZone("GMT"), Locale.getDefault()).getTime());
        int i3 = Integer.parseInt(str6.replace("-", "").replace("+", "")) * 60;
        map2.put("C006", str6.contains("+") ? androidx.camera.camera2.internal.l.i(i3, "+") : androidx.camera.camera2.internal.l.i(i3, "-"));
        DisplayMetrics displayMetrics = activity.getResources().getDisplayMetrics();
        map2.put("C008", displayMetrics.widthPixels + ComposeSessionReplayConstants.CacheKeys.DIMENSION_SEPARATOR + displayMetrics.heightPixels);
        if (!f(activity, new String[]{"android.permission.BLUETOOTH", "android.permission.BLUETOOTH_CONNECT"}) || BluetoothAdapter.getDefaultAdapter() == null) {
            map3.put("C009", "RE03");
        } else {
            map2.put("C009", BluetoothAdapter.getDefaultAdapter().getName());
        }
        if (f(activity, new String[]{"android.permission.INTERNET", "android.permission.ACCESS_NETWORK_STATE", "android.permission.ACCESS_WIFI_STATE"})) {
            map2.put("C010", y(activity));
        } else {
            map3.put("C010", "RE03");
        }
        if (f(activity, new String[]{"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"})) {
            Location lastKnownLocation = ((LocationManager) activity.getSystemService(FirebaseAnalytics.Param.LOCATION)).getLastKnownLocation("gps");
            map2.put("C011", lastKnownLocation != null ? "" + lastKnownLocation.getLatitude() : "RE04");
        } else {
            str5 = "wifi";
            map3.put("C011", "RE03");
        }
        if (f(activity, new String[]{"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"})) {
            Location lastKnownLocation2 = ((LocationManager) activity.getSystemService(FirebaseAnalytics.Param.LOCATION)).getLastKnownLocation("gps");
            map2.put("C012", lastKnownLocation2 != null ? "" + lastKnownLocation2.getLongitude() : "RE04");
        } else {
            map3.put("C012", "RE03");
        }
        map2.put("C013", activity.getPackageName());
        if (in.swiggy.android.widgetlist.menufooter.di.a.b == null) {
            in.swiggy.android.widgetlist.menufooter.di.a.b = UUID.randomUUID().toString();
        }
        map2.put("C014", in.swiggy.android.widgetlist.menufooter.di.a.b);
        map2.put("C015", "0.9.1.0");
        map2.put("C016", "3DS_LOA_SDK_WIBM_020200_00968");
        String str7 = "android_id";
        if (f4652a != null) {
            map2.put("A001", Build.VERSION.SDK_INT >= 29 ? Settings.Secure.getString(activity.getContentResolver(), "android_id") : "android_id");
            if (Build.VERSION.SDK_INT >= 29) {
                map2.put("A002", Settings.Secure.getString(activity.getContentResolver(), "android_id"));
            } else if (androidx.compose.ui.graphics.b.a(activity, "android.permission.READ_PHONE_STATE") != 0) {
                map3.put("A002", "RE03");
            } else {
                for (SubscriptionInfo subscriptionInfo : SubscriptionManager.from(activity).getActiveSubscriptionInfoList()) {
                    map2.put("A002", Integer.valueOf(subscriptionInfo.getSubscriptionId()));
                    subscriptionInfo.getSubscriptionId();
                }
            }
            if (f4652a.getDeviceSoftwareVersion() == null) {
                map3.put("A003", "RE02");
            } else {
                map2.put("A003", f4652a.getDeviceSoftwareVersion());
            }
            try {
                String line1Number = f4652a.getLine1Number();
                if (line1Number == null || line1Number.isEmpty()) {
                    map3.put("A005", "RE02");
                } else {
                    map2.put("A005", f4652a.getLine1Number());
                }
            } catch (Exception e2) {
                LogInstrumentation.e("ExceptionMsg", e2.getMessage());
                map3.put("A005", "RE02");
            }
            if (f4652a.getNetworkOperator() == null || f4652a.getNetworkOperator().isEmpty()) {
                map3.put("A009", "RE02");
            } else {
                map2.put("A009", f4652a.getNetworkOperator());
            }
            if (f4652a.getNetworkOperatorName() == null || f4652a.getNetworkOperatorName().isEmpty()) {
                map3.put("A010", "RE02");
            } else {
                map2.put("A010", f4652a.getNetworkOperatorName());
            }
            map2.put("A008", f4652a.getNetworkCountryIso());
            map2.put("A011", "" + f4652a.getNetworkType());
            map2.put("A013", "" + f4652a.getPhoneType());
            if (f4652a.getSimCountryIso() == null || f4652a.getSimCountryIso().isEmpty()) {
                map3.put("A014", "RE02");
            } else {
                map2.put("A014", f4652a.getSimCountryIso());
            }
            if (f4652a.getSimOperator() == null || f4652a.getSimOperator().isEmpty()) {
                map3.put("A015", "RE02");
            } else {
                map2.put("A015", f4652a.getSimOperator());
            }
            if (f4652a.getSimOperatorName() == null || f4652a.getSimOperatorName().isEmpty()) {
                map3.put("A016", "RE02");
            } else {
                map2.put("A016", f4652a.getSimOperatorName());
            }
            String str8 = "0";
            map2.put("A152", ((AudioManager) activity.getSystemService("audio")).getRingerMode() != 0 ? "1" : "0");
            map2.put("A151", "0");
            map2.put("A144", f4652a.getNetworkCountryIso());
            int i4 = Build.VERSION.SDK_INT;
            if (i4 >= 30) {
                G(activity);
                if (G(activity).isEmpty()) {
                    map3.put("A146", "RE02");
                } else {
                    map2.put("A146", G(activity));
                }
            } else {
                map3.put("A146", "RE02");
            }
            String str9 = str5;
            map2.put("A147", ((WifiManager) activity.getSystemService(str9)).getConnectionInfo().getSSID());
            if (i4 >= 29) {
                map2.put("A148", ((ConnectivityManager) activity.getSystemService("connectivity")).getNetworkInfo(1).getTypeName());
            } else {
                map3.put("A148", "RE02");
            }
            if (i4 < 30) {
                obj3 = "RE04";
                map3.put("A145", "RE02");
            } else if (Settings.Secure.getString(activity.getContentResolver(), "android_id") == null) {
                obj3 = "RE04";
                map3.put("A145", obj3);
            } else {
                obj3 = "RE04";
                map2.put("A145", Settings.Secure.getString(activity.getContentResolver(), "android_id"));
            }
            if (i4 < 29) {
                map3.put("A149", "RE02");
            } else if (c(activity, map3) != null) {
                map2.put("A149", c(activity, map3));
                c(activity, map3);
            } else {
                map3.put("A149", "RE03");
            }
            if (androidx.compose.ui.graphics.b.a(activity, "android.permission.READ_PHONE_STATE") != 0) {
                map3.put("A143", "RE03");
            } else {
                map2.put("A143", String.valueOf(((SubscriptionManager) activity.getSystemService("telephony_subscription_service")).getActiveSubscriptionInfoList()));
            }
            if (i4 >= 28) {
                map2.put("A138", String.valueOf(f4652a.getSimCarrierId()));
                map2.put("A139", String.valueOf(f4652a.getSimCarrierIdName()));
                map2.put("A140", String.valueOf(f4652a.getSimCarrierId()));
                map2.put("A141", String.valueOf(f4652a.getSimCarrierId()));
                map2.put("A142", String.valueOf(f4652a.getSimCarrierIdName()));
                try {
                    if (((WifiRttManager) activity.getSystemService("wifirtt")).isAvailable()) {
                        str8 = "1";
                    }
                } catch (Exception unused2) {
                }
                map2.put("A150", str8);
            } else {
                map3.put("A138", "RE02");
                map3.put("A139", "RE02");
                map3.put("A140", "RE02");
                map3.put("A141", "RE02");
                map3.put("A142", "RE02");
                map3.put("A150", "RE02");
            }
            if (i4 >= 29) {
                map3.put("A017", obj3);
            } else if (androidx.compose.ui.graphics.b.a(activity, "android.permission.READ_PHONE_STATE") != 0) {
                map3.put("A017", "RE03");
            } else {
                for (SubscriptionInfo subscriptionInfo2 : SubscriptionManager.from(activity).getActiveSubscriptionInfoList()) {
                    map2.put("A017", subscriptionInfo2.getIccId());
                    subscriptionInfo2.getIccId();
                }
            }
            map2.put("A018", "" + f4652a.getSimState());
            if (f4652a.getVoiceMailAlphaTag() == null || f4652a.getVoiceMailAlphaTag().isEmpty()) {
                map3.put("A019", "RE02");
            } else {
                map2.put("A019", f4652a.getVoiceMailAlphaTag());
            }
            String voiceMailNumber = f4652a.getVoiceMailNumber();
            if (voiceMailNumber == null || voiceMailNumber.isEmpty()) {
                map3.put("A020", "RE02");
            } else {
                map2.put("A020", f4652a.getVoiceMailNumber());
            }
            map2.put("A021", "" + f4652a.hasIccCard());
            map2.put("A023", "" + f4652a.isNetworkRoaming());
            if (f4652a.getGroupIdLevel1() != null) {
                map2.put("A004", f4652a.getGroupIdLevel1());
            } else {
                map3.put("A004", "RE02");
            }
            map2.put("A006", f4652a.getMmsUAProfUrl());
            map2.put("A007", f4652a.getMmsUserAgent());
            map2.put("A024", "" + f4652a.isSmsCapable());
            map2.put("A026", "" + f4652a.isVoiceCapable());
            map2.put("A012", "" + f4652a.getPhoneCount());
            map2.put("A022", "" + f4652a.isHearingAidCompatibilitySupported());
            map2.put("A025", "" + f4652a.isTtyModeSupported());
            map2.put("A027", "" + f4652a.isWorldPhone());
            str2 = str9;
            obj = obj3;
            str = "";
        } else {
            str = "";
            str2 = str5;
            obj = "RE04";
            str7 = "android_id";
            map3.put("A001", "RE03");
            map3.put("A002", "RE03");
            map3.put("A003", "RE03");
            map3.put("A004", "RE03");
            map3.put("A005", "RE03");
            map3.put("A006", "RE03");
            map3.put("A007", "RE03");
            map3.put("A008", "RE03");
            map3.put("A009", "RE03");
            map3.put("A010", "RE03");
            map3.put("A011", "RE03");
            map3.put("A012", "RE03");
            map3.put("A013", "RE03");
            map3.put("A014", "RE03");
            map3.put("A015", "RE03");
            map3.put("A016", "RE03");
            map3.put("A138", "RE03");
            map3.put("A139", "RE03");
            map3.put("A140", "RE03");
            map3.put("A141", "RE03");
            map3.put("A142", "RE03");
            map3.put("A144", "RE03");
            map3.put("A145", "RE03");
            map3.put("A146", "RE03");
            map3.put("A147", "RE03");
            map3.put("A148", "RE03");
            map3.put("A150", "RE03");
            map3.put("A151", "RE03");
            map3.put("A152", "RE03");
            map3.put("A017", "RE03");
            map3.put("A018", "RE03");
            map3.put("A019", "RE03");
            map3.put("A020", "RE03");
            map3.put("A021", "RE03");
            map3.put("A022", "RE03");
            map3.put("A023", "RE03");
            map3.put("A024", "RE03");
            map3.put("A025", "RE03");
            map3.put("A026", "RE03");
            map3.put("A027", "RE03");
        }
        if (b != null) {
            activity2 = activity;
            WifiManager wifiManager2 = (WifiManager) activity2.getSystemService(str2);
            WifiInfo connectionInfo = wifiManager2.getConnectionInfo();
            if (Build.VERSION.SDK_INT < 30) {
                i();
                map = map2;
                map.put("A028", i());
                str3 = "RE02";
            } else {
                str3 = r12;
                map = map2;
                map3.put("A028", str3);
            }
            map.put("A029", connectionInfo.getBSSID());
            str4 = str;
            if (d(activity2, map3, wifiManager2, connectionInfo).equals(str4)) {
                map3.put("A030", "RE03");
            } else {
                map.put("A030", d(activity2, map3, wifiManager2, connectionInfo));
                d(activity2, map3, wifiManager2, connectionInfo);
            }
            map.put("A031", str4 + connectionInfo.getNetworkId());
            map.put("A037", str4 + wifiManager2.isScanAlwaysAvailable());
            map.put("A032", str4 + b.is5GHzBandSupported());
            map.put("A033", str4 + b.isDeviceToApRttSupported());
            map.put("A034", str4 + b.isEnhancedPowerReportingSupported());
            map.put("A035", str4 + b.isP2pSupported());
            map.put("A036", str4 + b.isPreferredNetworkOffloadSupported());
            map.put("A038", str4 + wifiManager2.isTdlsSupported());
        } else {
            activity2 = activity;
            str3 = r12;
            map = map2;
            str4 = str;
            map3.put("A028", "RE03");
            map3.put("A029", "RE03");
            map3.put("A030", "RE03");
            map3.put("A031", "RE03");
            map3.put("A032", "RE03");
            map3.put("A033", "RE03");
            map3.put("A034", "RE03");
            map3.put("A035", "RE03");
            map3.put("A036", "RE03");
            map3.put("A037", "RE03");
            map3.put("A038", "RE03");
        }
        e(map, map3);
        if (f4653c == null || f4654d == null) {
            obj2 = obj;
            map3.put("A039", "RE03");
            map3.put("A040", "RE03");
            map3.put("A041", "RE03");
        } else {
            BluetoothAdapter adapter = ((BluetoothManager) activity2.getSystemService(CarrierType.BLUETOOTH)).getAdapter();
            if (adapter.getBondedDevices().isEmpty()) {
                obj2 = obj;
                map3.put("A040", obj2);
            } else {
                obj2 = obj;
                map.put("A040", adapter.getBondedDevices().toString());
            }
            map.put("A041", str4 + f4654d.isEnabled());
        }
        map.put("A042", Build.BOARD);
        map.put("A043", Build.BOOTLOADER);
        map.put("A044", Build.BRAND);
        map.put("A045", Build.DEVICE);
        map.put("A046", Build.DISPLAY);
        map.put("A047", Build.FINGERPRINT);
        map.put("A048", Build.HARDWARE);
        map.put("A049", Build.ID);
        map.put("A050", Build.MANUFACTURER);
        map.put("A051", Build.PRODUCT);
        map.put("A052", Build.RADIO);
        int i5 = Build.VERSION.SDK_INT;
        if (i5 < 29 && i5 < 26) {
            map3.put("A053", str3);
        } else {
            map3.put("A053", obj2);
        }
        map.put("A054", Build.SUPPORTED_32_BIT_ABIS);
        map.put("A055", Build.SUPPORTED_64_BIT_ABIS);
        StringBuilder sbP = com.swiggy.assure.v1.x0.p("A056", Build.TAGS, str4, map);
        sbP.append(Build.TIME);
        map.put("A057", sbP.toString());
        map.put("A058", Build.TYPE);
        map.put("A059", Build.USER);
        map.put("A060", Build.VERSION.CODENAME);
        map.put("A061", Build.VERSION.INCREMENTAL);
        try {
            map.put("A062", str4 + Build.VERSION.PREVIEW_SDK_INT);
        } catch (NoSuchFieldError unused3) {
            map3.put("A062", str3);
        }
        int i6 = Build.VERSION.SDK_INT;
        map.put("A063", Integer.toString(i6));
        StringBuilder sbP2 = com.swiggy.assure.v1.x0.p("A064", Build.VERSION.SECURITY_PATCH, str4, map);
        sbP2.append(Settings.Secure.getInt(activity2.getContentResolver(), "accessibility_display_inversion_enabled", -1));
        StringBuilder sbP3 = com.swiggy.assure.v1.x0.p("A065", sbP2.toString(), str4, map);
        sbP3.append(Settings.Secure.getInt(activity2.getContentResolver(), "accessibility_enabled", -1));
        map.put("A066", sbP3.toString());
        if (i6 < 26) {
            map.put("A067", str4 + Settings.Secure.getInt(activity2.getContentResolver(), "speak_password", -1));
        } else {
            map3.put("A067", str3);
        }
        StringBuilder sbP4 = com.swiggy.assure.v1.x0.p("A068", str4 + Settings.Secure.getInt(activity2.getContentResolver(), "allowed_geolocation_origins", -1), str4, map);
        sbP4.append(Settings.Secure.getString(activity2.getContentResolver(), str7));
        map.put("A069", sbP4.toString());
        if (i6 > 31) {
            map.put("A070", "-1");
        } else {
            map.put("A070", str4 + Settings.Global.getInt(activity2.getContentResolver(), "data_roaming", -1));
        }
        StringBuilder sbP5 = com.swiggy.assure.v1.x0.p("A071", str4 + Settings.Secure.getInt(activity2.getContentResolver(), "default_input_method", -1), str4, map);
        sbP5.append(Settings.Global.getInt(activity2.getContentResolver(), "device_provisioned", -1));
        map.put("A072", sbP5.toString());
        map.put("A073", b(activity2));
        map.put("A074", C(activity2));
        map.put("A075", str4 + Settings.Secure.getInt(activity2.getContentResolver(), "input_method_selector_visibility", -1));
        StringBuilder sbP6 = com.swiggy.assure.v1.x0.p("A076", Settings.Secure.getString(activity2.getContentResolver(), "install_non_market_apps").equals("1") ? "true" : in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, str4, map);
        sbP6.append(Settings.Secure.getInt(activity2.getContentResolver(), "location_mode", -1));
        StringBuilder sbP7 = com.swiggy.assure.v1.x0.p("A077", sbP6.toString(), str4, map);
        sbP7.append(Settings.Secure.getInt(activity2.getContentResolver(), "skip_first_use_hints", -1));
        map.put("A078", sbP7.toString());
        StringBuilder sbP8 = com.swiggy.assure.v1.x0.p("A079", str3, str4, map3);
        sbP8.append(Settings.Secure.getInt(activity2.getContentResolver(), "tts_default_pitch", -1));
        StringBuilder sbP9 = com.swiggy.assure.v1.x0.p("A080", sbP8.toString(), str4, map);
        sbP9.append(Settings.Secure.getInt(activity2.getContentResolver(), "tts_default_rate", -1));
        StringBuilder sbP10 = com.swiggy.assure.v1.x0.p("A081", sbP9.toString(), str4, map);
        sbP10.append(Settings.Secure.getInt(activity2.getContentResolver(), "tts_default_synth", -1));
        StringBuilder sbP11 = com.swiggy.assure.v1.x0.p("A082", sbP10.toString(), str4, map);
        sbP11.append(Settings.Secure.getInt(activity2.getContentResolver(), "tts_enabled_plugins", -1));
        map.put("A111", com.swiggy.gandalf.widgets.v2.h.p(activity2, "ringtone", -1, com.swiggy.assure.v1.x0.p("A110", com.swiggy.gandalf.widgets.v2.h.p(activity2, "mute_streams_affected", -1, com.swiggy.assure.v1.x0.p("A109", com.swiggy.gandalf.widgets.v2.h.p(activity2, "notification_sound", -1, com.swiggy.assure.v1.x0.p("A108", com.swiggy.gandalf.widgets.v2.h.p(activity2, "mode_ringer_streams_affected", -1, com.swiggy.assure.v1.x0.p("A107", com.swiggy.gandalf.widgets.v2.h.p(activity2, "haptic_feedback_enabled", -1, com.swiggy.assure.v1.x0.p("A106", com.swiggy.gandalf.widgets.v2.h.p(activity2, "font_scale", -1, com.swiggy.assure.v1.x0.p("A105", com.swiggy.gandalf.widgets.v2.h.p(activity2, "end_button_behavior", -1, com.swiggy.assure.v1.x0.p("A104", com.swiggy.gandalf.widgets.v2.h.p(activity2, "dtmf_tone", -1, com.swiggy.assure.v1.x0.p("A103", com.swiggy.gandalf.widgets.v2.h.p(activity2, "dtmf_tone_type", -1, com.swiggy.assure.v1.x0.p("A102", com.swiggy.gandalf.widgets.v2.h.p(activity2, "date_format", -1, com.swiggy.assure.v1.x0.p("A101", com.swiggy.gandalf.widgets.v2.h.p(activity2, "bluetooth_discoverability_timeout", -1, com.swiggy.assure.v1.x0.p("A100", com.swiggy.gandalf.widgets.v2.h.p(activity2, "bluetooth_discoverability", -1, com.swiggy.assure.v1.x0.p("A099", com.swiggy.gandalf.widgets.v2.h.p(activity2, "accelerometer_rotation", -1, com.swiggy.assure.v1.x0.p("A083", sbP11.toString(), str4, map)), str4, map)), str4, map)), str4, map)), str4, map)), str4, map)), str4, map)), str4, map)), str4, map)), str4, map)), str4, map)), str4, map)), str4, map)));
        int i7 = Settings.System.getInt(activity2.getContentResolver(), "screen_brightness", -1);
        if (i7 > 10 || i7 == -1) {
            i7 = 5;
        }
        map.put("A112", str4 + i7);
        map.put("A123", com.swiggy.gandalf.widgets.v2.h.p(activity2, "vibrate_when_ringing", -1, com.swiggy.assure.v1.x0.p("A122", com.swiggy.gandalf.widgets.v2.h.p(activity2, "vibrate_on", -1, com.swiggy.assure.v1.x0.p("A121", com.swiggy.gandalf.widgets.v2.h.p(activity2, "user_rotation", -1, com.swiggy.assure.v1.x0.p("A120", com.swiggy.gandalf.widgets.v2.h.p(activity2, "time_12_24", -1, com.swiggy.assure.v1.x0.p("A119", com.swiggy.gandalf.widgets.v2.h.p(activity2, "show_password", -1, com.swiggy.assure.v1.x0.p("A118", com.swiggy.gandalf.widgets.v2.h.p(activity2, "auto_replace", -1, com.swiggy.assure.v1.x0.p("A117", com.swiggy.gandalf.widgets.v2.h.p(activity2, "auto_punctuate", -1, com.swiggy.assure.v1.x0.p("A116", com.swiggy.gandalf.widgets.v2.h.p(activity2, "auto_caps", -1, com.swiggy.assure.v1.x0.p("A115", com.swiggy.gandalf.widgets.v2.h.p(activity2, "sound_effects_enabled", -1, com.swiggy.assure.v1.x0.p("A114", com.swiggy.gandalf.widgets.v2.h.p(activity2, "screen_off_timeout", -1, com.swiggy.assure.v1.x0.p("A113", com.swiggy.gandalf.widgets.v2.h.p(activity2, "screen_brightness_mode", -1, new StringBuilder(str4)), str4, map)), str4, map)), str4, map)), str4, map)), str4, map)), str4, map)), str4, map)), str4, map)), str4, map)), str4, map)));
        activity2.getPackageManager();
        map.put("A124", str4 + activity2.getPackageManager().isSafeMode());
        map.put("A125", F(activity2));
        String installerPackageName = activity2.getPackageManager().getInstallerPackageName(activity2.getPackageName());
        if (installerPackageName == null) {
            map3.put("A126", str3);
        } else {
            map.put("A126", installerPackageName);
        }
        map.put("A127", String.valueOf(activity2.getPackageManager().getSystemAvailableFeatures().length));
        map.put("A128", String.valueOf(activity2.getPackageManager().getSystemSharedLibraryNames().length));
        map.put("A129", Environment.getExternalStorageState());
        map.put("A130", String.valueOf(Resources.getSystem().getAssets().getLocales().length));
        map.put("A131", str4 + activity2.getResources().getDisplayMetrics().density);
        map.put("A132", str4 + activity2.getResources().getDisplayMetrics().densityDpi);
        map.put("A133", str4 + activity2.getResources().getDisplayMetrics().scaledDensity);
        map.put("A134", str4 + activity2.getResources().getDisplayMetrics().xdpi);
        map.put("A135", str4 + activity2.getResources().getDisplayMetrics().ydpi);
        StringBuilder sbP12 = com.swiggy.assure.v1.x0.p("A084", str4 + Settings.Global.getInt(activity2.getContentResolver(), "adb_enabled", -1), str4, map);
        sbP12.append(Settings.Global.getInt(activity2.getContentResolver(), "wifi_networks_available_notification_on", -1));
        StringBuilder sbP13 = com.swiggy.assure.v1.x0.p("A098", sbP12.toString(), str4, map);
        sbP13.append(Settings.Global.getInt(activity2.getContentResolver(), "airplane_mode_radios", -1));
        StringBuilder sbP14 = com.swiggy.assure.v1.x0.p("A085", sbP13.toString(), str4, map);
        sbP14.append(Settings.Global.getInt(activity2.getContentResolver(), "always_finish_activities", -1));
        StringBuilder sbP15 = com.swiggy.assure.v1.x0.p("A086", sbP14.toString(), str4, map);
        sbP15.append(Settings.Global.getInt(activity2.getContentResolver(), "animator_duration_scale", -1));
        StringBuilder sbP16 = com.swiggy.assure.v1.x0.p("A087", sbP15.toString(), str4, map);
        sbP16.append(Settings.Global.getInt(activity2.getContentResolver(), "auto_time", -1));
        StringBuilder sbP17 = com.swiggy.assure.v1.x0.p("A088", sbP16.toString(), str4, map);
        sbP17.append(Settings.Global.getInt(activity2.getContentResolver(), "auto_time_zone", -1));
        StringBuilder sbP18 = com.swiggy.assure.v1.x0.p("A089", sbP17.toString(), str4, map);
        sbP18.append(Settings.Global.getInt(activity2.getContentResolver(), "development_settings_enabled", -1));
        StringBuilder sbP19 = com.swiggy.assure.v1.x0.p("A090", sbP18.toString(), str4, map);
        sbP19.append(Settings.Global.getInt(activity2.getContentResolver(), "http_proxy", -1));
        StringBuilder sbP20 = com.swiggy.assure.v1.x0.p("A091", sbP19.toString(), str4, map);
        sbP20.append(Settings.Global.getInt(activity2.getContentResolver(), "network_preference", -1));
        StringBuilder sbP21 = com.swiggy.assure.v1.x0.p("A092", sbP20.toString(), str4, map);
        sbP21.append(Settings.Global.getInt(activity2.getContentResolver(), "stay_on_while_plugged_in", -1));
        StringBuilder sbP22 = com.swiggy.assure.v1.x0.p("A093", sbP21.toString(), str4, map);
        sbP22.append(Settings.Global.getInt(activity2.getContentResolver(), "transition_animation_scale", -1));
        StringBuilder sbP23 = com.swiggy.assure.v1.x0.p("A094", sbP22.toString(), str4, map);
        sbP23.append(Settings.Global.getInt(activity2.getContentResolver(), "usb_mass_storage_enabled", -1));
        StringBuilder sbP24 = com.swiggy.assure.v1.x0.p("A095", sbP23.toString(), str4, map);
        sbP24.append(Settings.Global.getInt(activity2.getContentResolver(), "use_google_mail", -1));
        StringBuilder sbP25 = com.swiggy.assure.v1.x0.p("A096", sbP24.toString(), str4, map);
        sbP25.append(Settings.Global.getInt(activity2.getContentResolver(), "wait_for_debugger", -1));
        map.put("A097", sbP25.toString());
        map.put("A136", str4 + new StatFs(Environment.getRootDirectory().getAbsolutePath()).getTotalBytes());
        map.put("A137", str4 + WebSettings.getDefaultUserAgent(activity2));
        DeviceInfo deviceInfo = new DeviceInfo();
        deviceInfo.setDV("1.5");
        deviceInfo.setDD(map);
        if (!map3.isEmpty()) {
            deviceInfo.setDPNA(map3);
        }
        return deviceInfo;
    }

    public static final void k(View view, float f2) {
        view.getClass();
        if (f2 >= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.height = (int) f2;
            view.setLayoutParams(layoutParams);
        } else {
            ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
            layoutParams2.height = -2;
            view.setLayoutParams(layoutParams2);
        }
    }

    public static final void l(View view, int i2) {
        view.getClass();
        if (i2 >= 0) {
            view.getLayoutParams().height = i2;
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.height = -1;
        view.setLayoutParams(layoutParams);
    }

    public static Typeface m(Typeface typeface, int i2, boolean z) {
        return Typeface.create(typeface, i2, z);
    }

    public static Bitmap n(Picture picture) {
        return Bitmap.createBitmap(picture);
    }

    public static final NetworkRequest o(int[] iArr, int[] iArr2) {
        iArr.getClass();
        iArr2.getClass();
        NetworkRequest.Builder builder = new NetworkRequest.Builder();
        for (int i2 : iArr) {
            try {
                builder.addCapability(i2);
            } catch (IllegalArgumentException e2) {
                androidx.work.r rVarE = androidx.work.r.e();
                String str = androidx.work.impl.utils.k.b;
                String str2 = androidx.work.impl.utils.k.b;
                String str3 = "Ignoring adding capability '" + i2 + '\'';
                if (rVarE.f12906a <= 5) {
                    Log.w(str2, str3, e2);
                }
            }
        }
        for (int i3 : iArr2) {
            builder.addTransportType(i3);
        }
        NetworkRequest networkRequestBuild = builder.build();
        networkRequestBuild.getClass();
        return networkRequestBuild;
    }

    public static androidx.work.impl.utils.k p(int[] iArr, int[] iArr2) {
        return new androidx.work.impl.utils.k(o(iArr, iArr2));
    }

    public static TextClassifier q(Context context, SelectedTextType selectedTextType) {
        String str;
        TextClassificationManager textClassificationManager = (TextClassificationManager) context.getSystemService(TextClassificationManager.class);
        int i2 = k0.f5172a[selectedTextType.ordinal()];
        if (i2 == 1) {
            str = "edittext";
        } else {
            if (i2 != 2) {
                androidx.work.impl.model.p.j();
                return null;
            }
            str = "textview";
        }
        return textClassificationManager.createTextClassificationSession(new TextClassificationContext.Builder(context.getPackageName(), str).build());
    }

    public static TypefaceSpan r(Typeface typeface) {
        return new TypefaceSpan(typeface);
    }

    public static Executor s(Context context) {
        return context.getMainExecutor();
    }

    public static int t(Object obj) {
        return ((Icon) obj).getResId();
    }

    public static String u(Object obj) {
        return ((Icon) obj).getResPackage();
    }

    public static int v(ViewConfiguration viewConfiguration) {
        return viewConfiguration.getScaledHoverSlop();
    }

    public static int w(Object obj) {
        return ((Icon) obj).getType();
    }

    public static Uri x(Object obj) {
        return ((Icon) obj).getUri();
    }

    public static String y(Context context) {
        for (NetworkInfo networkInfo : ((ConnectivityManager) context.getSystemService("connectivity")).getAllNetworkInfo()) {
            if (networkInfo.getTypeName().equalsIgnoreCase(UPIConstants.WIFI) && networkInfo.isConnected()) {
                if (f(context, new String[]{"android.permission.ACCESS_WIFI_STATE"})) {
                    return Formatter.formatIpAddress(((WifiManager) context.getApplicationContext().getSystemService("wifi")).getConnectionInfo().getIpAddress());
                }
                return null;
            }
            if (networkInfo.getTypeName().equalsIgnoreCase("MOBILE") && networkInfo.isConnected()) {
                try {
                    Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
                    while (networkInterfaces.hasMoreElements()) {
                        Enumeration<InetAddress> inetAddresses = networkInterfaces.nextElement().getInetAddresses();
                        while (inetAddresses.hasMoreElements()) {
                            InetAddress inetAddressNextElement = inetAddresses.nextElement();
                            if (!inetAddressNextElement.isLoopbackAddress() && (inetAddressNextElement instanceof Inet4Address)) {
                                return inetAddressNextElement.getHostAddress().toString();
                            }
                        }
                    }
                } catch (Exception e2) {
                    LogInstrumentation.e("Current IP", e2.toString());
                }
                return null;
            }
        }
        return null;
    }

    public static boolean z(NetworkRequest networkRequest, int i2) {
        networkRequest.getClass();
        return networkRequest.hasCapability(i2);
    }
}
