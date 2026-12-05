package in.juspay.hypersdk.safe;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.ViewGroup;
import android.view.ViewManager;
import android.view.ViewParent;
import android.webkit.CookieManager;
import android.webkit.URLUtil;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.camera.camera2.internal.l;
import com.appsflyer.internal.i;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.webView.WebViewInstrumentationCallbacks;
import com.payu.threedsbase.constants.APIConstants;
import in.juspay.airborne.services.FileProviderService;
import in.juspay.airborne.services.Workspace;
import in.juspay.hyper.constants.Labels;
import in.juspay.hyper.constants.LogSubCategory;
import in.juspay.hyper.core.ExecutorManager;
import in.juspay.hyper.core.JuspayLogger;
import in.juspay.hypersdk.R;
import in.juspay.hypersdk.core.AcsInterface;
import in.juspay.hypersdk.core.DuiInterface;
import in.juspay.hypersdk.core.GodelJsInterface;
import in.juspay.hypersdk.core.JuspayServices;
import in.juspay.hypersdk.core.JuspayWebViewConfigurationCallback;
import in.juspay.hypersdk.core.PaymentConstants;
import in.juspay.hypersdk.core.PaymentUtils;
import in.juspay.hypersdk.core.SdkTracker;
import in.juspay.hypersdk.data.PaymentSessionInfo;
import in.juspay.hypersdk.utils.Utils;
import in.juspay.hypersdk.utils.network.HyperNetUtils;
import in.swiggy.android.tejas.feature.listing.v;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.io.SequenceInputStream;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.GZIPInputStream;
import okhttp3.Response;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
@Instrumented
public class Godel {
    private static final String GODEL = "Godel";
    private static final String LOG_TAG = "PaymentUtils";
    private static final long ON_EXCEPTION_GODEL_OFF_STICKINESS = 86400000;

    @NonNull
    private final AcsInterface acsInterface;

    @NonNull
    private final JSONObject bundleParameters;

    @NonNull
    private JSONObject config;

    @NonNull
    private final Context context;

    @NonNull
    private final DuiInterface duiInterface;

    @NonNull
    private final JuspayServices juspayServices;

    @NonNull
    private final JuspayWebChromeClient juspayWebChromeClient;

    @NonNull
    private final JuspayWebView juspayWebView;

    @NonNull
    private final JuspayWebViewClient juspayWebViewClient;
    private final JuspayWebViewConfigurationCallback juspayWebViewConfigurationCallback;

    @NonNull
    private final PaymentSessionInfo paymentSessionInfo;
    private final JSONObject processPayload;

    @NonNull
    private final SdkTracker sdkTracker;

    @NonNull
    private final Workspace workspace;

    @NonNull
    private final List<String> allowedDeeplinkPackages = new ArrayList();
    public boolean isRupaySupportedAdded = false;

    public Godel(@NonNull JuspayServices juspayServices) {
        Context context = juspayServices.getContext();
        this.context = context;
        this.juspayServices = juspayServices;
        this.workspace = juspayServices.getWorkspace();
        Activity activity = juspayServices.getActivity();
        JuspayWebView juspayWebView = new JuspayWebView(activity != null ? activity : context);
        this.juspayWebView = juspayWebView;
        this.juspayWebViewClient = new JuspayWebViewClient(this, juspayWebView);
        this.juspayWebChromeClient = new JuspayWebChromeClient(this);
        this.acsInterface = new AcsInterface(juspayServices);
        this.juspayWebViewConfigurationCallback = juspayServices.getWebViewConfigurationCallback();
        this.sdkTracker = juspayServices.getSdkTracker();
        this.duiInterface = juspayServices.getJBridge();
        this.paymentSessionInfo = juspayServices.getPaymentSessionInfo();
        this.bundleParameters = juspayServices.getSessionInfo().getBundleParams();
        this.processPayload = juspayServices.getLastProcessPayload();
        this.config = new JSONObject();
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0075  */
    private WebResourceResponse addAcsToJSFile(@NonNull WebResourceRequest webResourceRequest, @NonNull String str, @NonNull String str2, @NonNull JSONObject jSONObject, @NonNull JSONObject jSONObject2) {
        InputStream dataFromGetRequest;
        Response postRequestConnection;
        String strGroup;
        try {
            if (!str.equals(APIConstants.HTTP_REQUEST_TYPE_POST)) {
                if (str.equals(APIConstants.HTTP_REQUEST_TYPE_GET)) {
                    dataFromGetRequest = getDataFromGetRequest(new HyperNetUtils(this.context, jSONObject2.optInt("connection_timeout", 10000), jSONObject2.optInt("read_timeout", 10000)), webResourceRequest);
                    postRequestConnection = null;
                }
                return null;
            }
            postRequestConnection = getPostRequestConnection(jSONObject2, jSONObject, webResourceRequest);
            dataFromGetRequest = getDataAcsFromPostRequest(postRequestConnection, str2);
            InputStream inputStream = dataFromGetRequest;
            if (postRequestConnection == null) {
                return null;
            }
            String strHeader = postRequestConnection.header("content-type");
            String strSubstring = (strHeader == null || strHeader.indexOf(59) <= -1) ? strHeader : strHeader.substring(0, strHeader.indexOf(59));
            if (strHeader == null || strHeader.indexOf(59) <= -1) {
                strGroup = null;
            } else {
                Matcher matcher = Pattern.compile("charset=([\\w-_]+)").matcher(strHeader);
                if (matcher.find()) {
                    strGroup = matcher.group(1);
                } else {
                    strGroup = null;
                }
            }
            HashMap map = new HashMap();
            for (Map.Entry<String, List<String>> entry : postRequestConnection.getHeaders().toMultimap().entrySet()) {
                String key = entry.getKey();
                List<String> value = entry.getValue();
                StringBuilder sb = new StringBuilder();
                for (String str3 : value) {
                    if (sb.length() == 0) {
                        sb = new StringBuilder(str3);
                    } else {
                        sb.append(",");
                        sb.append(str3);
                    }
                }
                map.put(key, sb.toString());
            }
            int code = postRequestConnection.getCode();
            String message = postRequestConnection.getMessage();
            if (inputStream != null) {
                return new WebResourceResponse(strSubstring, strGroup, code, message, map, inputStream);
            }
        } catch (Exception unused) {
        }
        return null;
    }

    @NonNull
    private String getAcsScript() {
        FileProviderService fileProviderService = this.juspayServices.getFileProviderService();
        StringBuilder sbZ = l.z("window.juspayContext = {}; juspayContext['web_lab_rules'] = " + getWebLabRules(), ", ");
        sbZ.append(fileProviderService.readFromFile(PaymentConstants.ACS));
        return sbZ.toString();
    }

    private String getConnectionData(Reader reader, int i2) {
        try {
            StringBuilder sb = new StringBuilder();
            char[] cArr = new char[i2];
            while (true) {
                int i3 = reader.read(cArr);
                if (i3 == -1) {
                    return sb.toString();
                }
                sb.append(cArr, 0, i3);
            }
        } catch (Exception unused) {
            return null;
        }
    }

    private InputStream getDataAcsFromPostRequest(Response response, @NonNull String str) {
        try {
            if (".html".matches(str)) {
                return handleHtmlFile(response);
            }
            if (!APIConstants.JS_EXTENSION.matches(str) && !".jsp".matches(str)) {
                return null;
            }
            return handleJsFile(response);
        } catch (Exception unused) {
            return null;
        }
    }

    private InputStream getDataFromGetRequest(@NonNull HyperNetUtils hyperNetUtils, @NonNull WebResourceRequest webResourceRequest) {
        try {
            return new SequenceInputStream(new ByteArrayInputStream(("window.addEventListener('load', function() { if(!window.GK) { " + getAcsScript() + " } });").getBytes(StandardCharsets.UTF_8)), hyperNetUtils.doGet(webResourceRequest.getUrl().toString(), webResourceRequest.getRequestHeaders(), null, null, null).getBody().byteStream());
        } catch (Exception unused) {
            return null;
        }
    }

    private List<Pattern> getExcludeUrlsPatternList() {
        LinkedList linkedList = null;
        try {
            LinkedList linkedList2 = new LinkedList();
            try {
                JSONArray jSONArray = this.config.getJSONArray("exclude_url_patterns");
                if (isNotNull(jSONArray)) {
                    for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                        linkedList2.add(Pattern.compile(jSONArray.get(i2).toString()));
                    }
                }
                return linkedList2;
            } catch (JSONException e2) {
                e = e2;
                linkedList = linkedList2;
                this.sdkTracker.trackAndLogException(LOG_TAG, "action", "system", Labels.System.UTIL, "Json Exception while fetching excludeUrlPatterns from config", e);
                return linkedList;
            } catch (Exception e3) {
                e = e3;
                linkedList = linkedList2;
                this.sdkTracker.trackAndLogException(LOG_TAG, "action", "system", Labels.System.UTIL, "Exception while compiling patterns in excludeUrlPatterns from config", e);
                return linkedList;
            }
        } catch (JSONException e4) {
            e = e4;
        } catch (Exception e5) {
            e = e5;
        }
    }

    private Response getPostRequestConnection(@NonNull JSONObject jSONObject, @NonNull JSONObject jSONObject2, @NonNull WebResourceRequest webResourceRequest) {
        try {
            String sessionAttribute = this.juspayServices.getJBridge().getSessionAttribute("iframe_form_data", "wait_for_me");
            JSONObject jSONObject3 = this.config.getJSONObject("waiting_time_postparams");
            int iOptInt = jSONObject3.optInt("interval", 50);
            for (int iOptInt2 = jSONObject3.optInt("total_time", 1000); sessionAttribute.equals("wait_for_me") && iOptInt2 > 0; iOptInt2 -= iOptInt) {
                TimeUnit.MILLISECONDS.sleep(iOptInt);
                sessionAttribute = this.juspayServices.getJBridge().getSessionAttribute("iframe_form_data", "wait_for_me");
            }
            if (sessionAttribute.equals("wait_for_me")) {
                return null;
            }
            this.juspayServices.getJBridge().setSessionAttribute("iframe_form_data", "wait_for_me");
            HashMap<String, String> map = toMap(sessionAttribute);
            HyperNetUtils hyperNetUtils = new HyperNetUtils(this.context, jSONObject.optInt("connection_timeout", 10000), jSONObject.optInt("read_timeout", 10000));
            HashMap map2 = new HashMap();
            Iterator<String> itKeys = jSONObject2.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                map2.put(next, jSONObject2.getString(next));
            }
            return hyperNetUtils.postUrl(new URL(webResourceRequest.getUrl().toString()), map2, map, new JSONObject(), (String) null);
        } catch (Exception unused) {
            return null;
        }
    }

    private List<String> getRupaySpecificDomains() {
        ArrayList arrayList = null;
        try {
            JSONArray jSONArray = this.config.getJSONArray("rupay_specific_domains");
            this.juspayServices.sdkDebug(LOG_TAG, "printing urlArray" + jSONArray);
            if (!isNotNull(jSONArray)) {
                return null;
            }
            int length = jSONArray.length();
            ArrayList arrayList2 = new ArrayList(length);
            for (int i2 = 0; i2 < length; i2++) {
                try {
                    arrayList2.add(jSONArray.get(i2).toString());
                } catch (JSONException e2) {
                    e = e2;
                    arrayList = arrayList2;
                } catch (Exception e3) {
                    e = e3;
                    arrayList = arrayList2;
                    this.sdkTracker.trackAndLogException(LOG_TAG, "action", "system", Labels.System.UTIL, "Exception while getting rupay urls from config", e);
                    return arrayList;
                }
            }
            return arrayList2;
        } catch (JSONException e4) {
            e = e4;
        } catch (Exception e5) {
            e = e5;
        }
        this.sdkTracker.trackAndLogException(LOG_TAG, "action", "system", Labels.System.UTIL, "Json Exception while fetching Rupay Urls from config", e);
        return arrayList;
    }

    private InputStream handleHtmlFile(Response response) {
        String connectionData;
        if (response == null) {
            return null;
        }
        try {
            String str = "<script>{ " + getAcsScript() + " } </script></body>";
            String strHeader = response.header("content-encoding");
            if (strHeader != null && strHeader.equalsIgnoreCase("gzip")) {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new GZIPInputStream(response.getBody().byteStream()), StandardCharsets.UTF_8), 8000);
                try {
                    connectionData = getConnectionData(bufferedReader, 8000);
                    bufferedReader.close();
                } catch (Throwable th) {
                    try {
                        bufferedReader.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } else if (strHeader == null || strHeader.equals("")) {
                BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(response.getBody().byteStream()), 8000);
                try {
                    connectionData = getConnectionData(bufferedReader2, 8000);
                    bufferedReader2.close();
                } catch (Throwable th3) {
                    try {
                        bufferedReader2.close();
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                    }
                    throw th3;
                }
            } else {
                connectionData = null;
            }
            if (connectionData != null) {
                return new ByteArrayInputStream(connectionData.replace("</body>", str).getBytes(StandardCharsets.UTF_8));
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    private InputStream handleJsFile(Response response) {
        if (response == null) {
            return null;
        }
        try {
            return new SequenceInputStream(new ByteArrayInputStream(("window.addEventListener('load', function() { if(!window.GK) { " + getAcsScript() + " } });").getBytes(StandardCharsets.UTF_8)), response.getBody().byteStream());
        } catch (Exception unused) {
            return null;
        }
    }

    private void initializeJuspayWebView(@NonNull Context context) {
        this.sdkTracker.trackAction("system", "info", Labels.System.INITIALISE_JUSPAY_WEBVIEW, "started", context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        this.juspayWebView.setId(R.id.juspay_browser_view);
        this.juspayWebView.setLayoutParams(layoutParams);
        this.juspayWebView.setHorizontalScrollBarEnabled(false);
        this.juspayWebView.setVerticalScrollBarEnabled(false);
        this.juspayWebView.addJavascriptInterface(this.acsInterface, "ACSGatekeeper");
        FileProviderService fileProviderService = this.juspayServices.getFileProviderService();
        this.paymentSessionInfo.setPaymentDetails(this.bundleParameters);
        fileProviderService.addToFileCacheWhiteList("acs.jsa");
        prepareWebView();
    }

    private boolean isAcsToBeAddedToResource(@NonNull URL url) {
        List<String> rupaySpecificDomains = getRupaySpecificDomains();
        if (rupaySpecificDomains == null) {
            return false;
        }
        Iterator<String> it = rupaySpecificDomains.iterator();
        while (it.hasNext()) {
            if (url.toString().toLowerCase(Locale.getDefault()).contains(it.next()) && url.getPath().toLowerCase(Locale.getDefault()).endsWith(APIConstants.JS_EXTENSION) && !url.getPath().toLowerCase(Locale.getDefault()).endsWith(".jsp")) {
                return true;
            }
        }
        return false;
    }

    private boolean isClientWhitelistedForWebViewAccess(String str) {
        JSONArray jSONArrayOptJSONArray = Utils.optJSONArray(Utils.optJSONObject(Utils.optJSONObject(this.juspayServices.getSdkConfigService().getSdkConfig(), "godelConfig"), "webViewAccess"), "whitelistedClientIds");
        for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
            try {
                if (str.contains(jSONArrayOptJSONArray.getString(i2))) {
                    return true;
                }
            } catch (JSONException e2) {
                this.sdkTracker.trackAndLogException(GODEL, "action", "system", Labels.System.GODEL_WEBVIEW_WHITELIST, "Failed to read whitelisted config", e2);
            }
        }
        return false;
    }

    private static boolean isNotNull(JSONArray jSONArray) {
        return (jSONArray == null || jSONArray == JSONObject.NULL) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onBrowserReady$0(Activity activity, String str, String str2, String str3) {
        addWebView(activity, str);
        loadPage(str2, str3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onBrowserReady$1(Activity activity, String str, String str2, String str3, String str4, String str5, String str6) {
        addWebView(activity, str);
        this.juspayWebView.loadDataWithBaseURL(str2, str3, str4, str5, str6);
    }

    private boolean shouldDisableGodel(Context context) {
        long jCurrentTimeMillis;
        if (context == null || !this.workspace.isInSharedPreference("GODEL_EXCEPTION_OFF")) {
            return false;
        }
        long jOptLong = getConfig().optLong("ON_EXCEPTION_GODEL_OFF_STICKINESS", ON_EXCEPTION_GODEL_OFF_STICKINESS);
        try {
            jCurrentTimeMillis = System.currentTimeMillis() - Long.parseLong(this.workspace.getFromSharedPreference("GODEL_EXCEPTION_OFF", String.valueOf(System.currentTimeMillis())));
        } catch (NumberFormatException e2) {
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            this.sdkTracker.trackAndLogException(GODEL, "action", LogSubCategory.Action.USER, Labels.User.SHOULD_DISABLE_GODEL, "Failed while parsing number", e2);
            jCurrentTimeMillis = jCurrentTimeMillis2;
        }
        this.sdkTracker.trackAction(LogSubCategory.Action.USER, "info", Labels.User.SHOULD_DISABLE_GODEL, "exception_info", this.workspace.getFromSharedPreference("EXCEPTION_INFO", null));
        if (jCurrentTimeMillis <= jOptLong) {
            return true;
        }
        this.workspace.removeFromSharedPreference("GODEL_EXCEPTION_OFF");
        this.workspace.removeFromSharedPreference("EXCEPTION_OFF");
        return false;
    }

    private WebResourceResponse shouldExcludeResource(@NonNull String str) {
        String str2;
        Pattern patternCompile = Pattern.compile(".*\\.(gif|jpg|jpeg|png)([;?].*)?$");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_4444);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmapCreateBitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        List<Pattern> excludeUrlsPatternList = getExcludeUrlsPatternList();
        if (excludeUrlsPatternList == null) {
            excludeUrlsPatternList = new ArrayList<>();
        }
        Iterator<Pattern> it = excludeUrlsPatternList.iterator();
        while (it.hasNext()) {
            if (it.next().matcher(str).matches()) {
                if (patternCompile.matcher(str).matches()) {
                    str2 = "text/html";
                } else {
                    byteArray = "[blocked]".getBytes();
                    str2 = "text/plain";
                }
                return new WebResourceResponse(str2, "utf-8", new ByteArrayInputStream(byteArray));
            }
        }
        return null;
    }

    private HashMap<String, String> toMap(@NonNull String str) {
        HashMap<String, String> map = new HashMap<>();
        try {
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                map.put(next, jSONObject.getString(next));
            }
            return map;
        } catch (JSONException unused) {
            JuspayLogger.d(LOG_TAG, "Not a json string. Passing as such");
            return null;
        }
    }

    private void turnOffGodelIfNeeded() {
        if (shouldDisableGodel(this.context)) {
            this.paymentSessionInfo.setGodelDisabled(PaymentConstants.GodelOffReasons.ON_GODEL_EXCEPTION);
        }
        if (!PaymentUtils.hasTelephonyService(this.juspayServices)) {
            this.juspayServices.sdkDebug(GODEL, "No telephony service found.. disabling JB");
            this.paymentSessionInfo.setGodelDisabled(PaymentConstants.GodelOffReasons.TELEPHONY_NOT_FOUND);
        }
        PaymentUtils.switchOffGodelIfLowOnMemory(this, this.juspayServices, this.paymentSessionInfo);
    }

    public void addWebView(Activity activity, String str) {
        initializeJuspayWebView(this.context);
        FrameLayout frameLayout = this.juspayServices.getContainer() != null ? (FrameLayout) this.juspayServices.getContainer().findViewById(Integer.parseInt(str)) : null;
        if (frameLayout != null || activity == null) {
            this.sdkTracker.trackAction("system", "error", Labels.System.ADD_WEBVIEW, "missing", "activity");
        } else {
            frameLayout = (FrameLayout) activity.findViewById(Integer.parseInt(str));
        }
        if (frameLayout == null) {
            this.sdkTracker.trackAction("system", "error", Labels.System.ADD_WEBVIEW, "missing", "view");
            return;
        }
        if (this.juspayWebView.getParent() == frameLayout) {
            this.sdkTracker.trackAction("system", "warning", Labels.System.ADD_WEBVIEW, "parent", "parent view is same as before");
            return;
        }
        turnOffGodelIfNeeded();
        ViewParent parent = this.juspayWebView.getParent();
        if (parent != null) {
            this.sdkTracker.trackAction("system", "warning", Labels.System.ADD_WEBVIEW, "parent", "already present");
            if (!(parent instanceof ViewGroup)) {
                this.sdkTracker.trackAction("system", "error", Labels.System.ADD_WEBVIEW, "parent", "not a ViewGroup");
                return;
            }
            ((ViewGroup) parent).removeView(this.juspayWebView);
        }
        frameLayout.addView(this.juspayWebView, 0);
    }

    public void exit() {
        ExecutorManager.runOnMainThread(new i(this, 26));
    }

    @NonNull
    public AcsInterface getAcsInterface() {
        return this.acsInterface;
    }

    @NonNull
    public List<String> getAllowedDeeplinkPackages() {
        return this.allowedDeeplinkPackages;
    }

    @NonNull
    public JSONObject getConfig() {
        return this.config;
    }

    @NonNull
    public Context getContext() {
        return this.context;
    }

    @NonNull
    public DuiInterface getDuiInterface() {
        return this.duiInterface;
    }

    @NonNull
    public JuspayServices getJuspayServices() {
        return this.juspayServices;
    }

    @NonNull
    public JuspayWebView getJuspayWebView() {
        return this.juspayWebView;
    }

    @NonNull
    public PaymentSessionInfo getPaymentSessionInfo() {
        return this.paymentSessionInfo;
    }

    public JSONObject getWebLabRules() {
        try {
            return this.config.getJSONObject("weblab");
        } catch (Exception e2) {
            this.sdkTracker.trackAndLogException(LOG_TAG, "action", "system", Labels.System.UTIL, "Unable to find weblab key in config", e2);
            return null;
        }
    }

    public boolean isDuiLoaded() {
        return true;
    }

    public void loadPage(String str, String str2) {
        try {
            this.bundleParameters.put(PaymentConstants.URL, str);
            this.bundleParameters.put("postData", str2);
        } catch (JSONException e2) {
            this.sdkTracker.trackAndLogException(GODEL, "lifecycle", LogSubCategory.LifeCycle.HYPER_SDK, Labels.System.LOAD_PAGE, "Failed to write to JSON bundle parameters", e2);
        }
        JuspayWebView juspayWebView = this.juspayWebView;
        if (str2 == null) {
            WebViewInstrumentationCallbacks.loadUrlCalled(juspayWebView);
            juspayWebView.loadUrl(str);
        } else {
            byte[] bytes = str2.getBytes();
            WebViewInstrumentationCallbacks.postUrlCalled(juspayWebView);
            juspayWebView.postUrl(str, bytes);
        }
    }

    public void onBrowserReady(final Activity activity, final String str, final String str2, final String str3, final String str4, final String str5, final String str6) {
        ExecutorManager.runOnMainThread(new Runnable() { // from class: in.juspay.hypersdk.safe.b
            @Override // java.lang.Runnable
            public final void run() {
                this.f27697a.lambda$onBrowserReady$1(activity, str6, str, str2, str3, str4, str5);
            }
        });
    }

    public void onDuiReady() {
        this.paymentSessionInfo.setGodelManager(this);
        this.juspayServices.getJBridge().attach(PaymentConstants.NETWORK_STATUS, "{}", "");
        setupAllowedDeeplinkPackages();
        this.sdkTracker.trackLifecycle(LogSubCategory.LifeCycle.HYPER_SDK, "info", Labels.HyperSdk.ON_DUI_READY, "class", "HyperFragment");
    }

    public void onDuiReleased() {
        this.sdkTracker.trackAction("system", "info", Labels.System.ON_DUI_RELEASED, "exit_sdk", JSONObject.NULL);
        exit();
        this.paymentSessionInfo.setGodelManager(null);
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    public void prepareWebView() {
        this.juspayWebView.getSettings().setJavaScriptEnabled(true);
        this.juspayWebView.getSettings().setDomStorageEnabled(true);
        JSONObject jSONObject = null;
        try {
            jSONObject = this.bundleParameters.getJSONObject(PaymentConstants.PAYLOAD);
            if (jSONObject.optBoolean("godel_receive_merchant_messages")) {
                this.juspayWebView.addJavascriptInterface(new GodelJsInterface(this.juspayServices), "GodelInterface");
            }
        } catch (JSONException e2) {
            this.sdkTracker.trackAndLogException(GODEL, "action", "system", Labels.System.INITIALISE_JUSPAY_WEBVIEW, "Initiate payload is missing", e2);
        }
        this.juspayWebView.setDefaultWebViewClient(this.juspayWebViewClient);
        this.juspayWebView.setDefaultWebChromeClient(this.juspayWebChromeClient);
        this.juspayWebView.getSettings().setAllowFileAccess(false);
        this.juspayWebView.getSettings().setCacheMode(-1);
        this.sdkTracker.trackAction("system", "info", Labels.System.INITIALISE_JUSPAY_WEBVIEW, "enabling_third_party_cookies", Boolean.TRUE);
        CookieManager.getInstance().setAcceptThirdPartyCookies(this.juspayWebView, true);
        if (!this.juspayServices.getJBridge().execute(PaymentConstants.NETWORK_STATUS, "", "{}", "").equals(String.valueOf(true))) {
            this.sdkTracker.trackAction("system", "info", Labels.System.INITIALISE_JUSPAY_WEBVIEW, "no_network", "Setting web view to load from cache if there is no network");
            this.juspayWebView.getSettings().setCacheMode(1);
        }
        if (this.bundleParameters.has("clearCookies") && this.bundleParameters.optBoolean("clearCookies")) {
            this.sdkTracker.trackAction("system", "info", Labels.System.INITIALISE_JUSPAY_WEBVIEW, "clearing", "cookies");
            PaymentUtils.clearCookies(this.juspayServices);
        }
        if (jSONObject == null) {
            this.sdkTracker.trackAction("system", "error", Labels.System.INITIALISE_JUSPAY_WEBVIEW, "missing", "JuspayWebView");
            return;
        }
        String strOptString = jSONObject.optString("clientId", "");
        if (this.juspayWebViewConfigurationCallback == null || !isClientWhitelistedForWebViewAccess(strOptString)) {
            return;
        }
        this.juspayWebViewConfigurationCallback.configureJuspayWebView(this.juspayWebView);
        this.sdkTracker.trackAction("system", "info", Labels.System.GODEL_WEBVIEW_WHITELIST, "configured", "JuspayWebView");
    }

    public void resetWebView() {
        JuspayWebView juspayWebView = this.juspayWebView;
        juspayWebView.setDefaultWebChromeClient(juspayWebView.getWebChromeClient());
        JuspayWebView juspayWebView2 = this.juspayWebView;
        juspayWebView2.setDefaultWebViewClient(juspayWebView2.getWebViewClient());
        this.juspayWebView.stopLoading();
        this.juspayWebView.removeJavascriptInterface("ACSGatekeeper");
        this.juspayWebView.clearHistory();
        this.juspayWebView.destroy();
        if (this.juspayWebView.getParent() != null) {
            ((ViewManager) this.juspayWebView.getParent()).removeView(this.juspayWebView);
        }
    }

    public void setConfig(@NonNull JSONObject jSONObject) {
        this.config = jSONObject;
    }

    public void setIsRupaySupportedAdded(boolean z) {
        this.isRupaySupportedAdded = z;
    }

    public void setupAllowedDeeplinkPackages() {
        JSONObject jSONObject = this.processPayload;
        JSONObject jSONObjectOptJSONObject = jSONObject != null ? jSONObject.optJSONObject(PaymentConstants.PAYLOAD) : null;
        if (jSONObjectOptJSONObject == null) {
            return;
        }
        JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("allowedDeepLinkPackages");
        this.allowedDeeplinkPackages.clear();
        if (jSONArrayOptJSONArray != null) {
            for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                String strOptString = jSONArrayOptJSONArray.optString(i2);
                if (strOptString != null) {
                    this.allowedDeeplinkPackages.add(strOptString);
                }
            }
        }
    }

    public WebResourceResponse shouldInterceptRequest(@NonNull WebResourceRequest webResourceRequest) {
        Godel godel;
        Exception exc;
        JSONArray jSONArrayOptJSONArray;
        Godel godel2;
        try {
            godel = null;
            int i2 = 0;
            try {
                if (!this.juspayServices.getSessionInfo().get("inject_acs_into_iframes", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT).equals("true") || !webResourceRequest.getMethod().equals(APIConstants.HTTP_REQUEST_TYPE_GET)) {
                    if (!webResourceRequest.getMethod().equals(APIConstants.HTTP_REQUEST_TYPE_POST) || (jSONArrayOptJSONArray = this.config.optJSONArray("post_urls")) == null) {
                        return null;
                    }
                    for (int i3 = 0; i3 < jSONArrayOptJSONArray.length(); i3++) {
                        JSONObject jSONObject = jSONArrayOptJSONArray.getJSONObject(i3);
                        if (Pattern.compile(jSONObject.getString(PaymentConstants.URL)).matcher(webResourceRequest.getUrl().toString()).find()) {
                            return addAcsToJSFile(webResourceRequest, APIConstants.HTTP_REQUEST_TYPE_POST, jSONObject.getString("file_type"), jSONObject.getJSONObject("headers"), jSONObject.getJSONObject("timeout"));
                        }
                    }
                    return null;
                }
                JSONArray jSONArrayOptJSONArray2 = this.config.optJSONArray("bank_js_urls_v2");
                if (jSONArrayOptJSONArray2 == null) {
                    try {
                        JSONArray jSONArrayOptJSONArray3 = this.config.optJSONArray("bank_js_urls");
                        if (jSONArrayOptJSONArray3 != null) {
                            for (int i4 = 0; i4 < jSONArrayOptJSONArray3.length(); i4++) {
                                if (Pattern.compile(jSONArrayOptJSONArray3.getString(i4)).matcher(webResourceRequest.getUrl().toString()).find()) {
                                    godel2 = this;
                                    try {
                                        return godel2.addAcsToJSFile(webResourceRequest, APIConstants.HTTP_REQUEST_TYPE_GET, ".*\\.jsp?$", new JSONObject(), new JSONObject());
                                    } catch (Exception e2) {
                                        e = e2;
                                    }
                                }
                                exc = e;
                                godel = godel2;
                                godel.sdkTracker.trackAndLogException(LOG_TAG, "action", "system", Labels.System.UTIL, "Exception while adding ACS to js file", exc);
                                return null;
                            }
                        }
                    } catch (Exception e3) {
                        e = e3;
                        godel2 = this;
                    }
                } else {
                    Godel godel3 = this;
                    int i5 = 0;
                    while (i5 < jSONArrayOptJSONArray2.length()) {
                        try {
                            JSONArray jSONArray = jSONArrayOptJSONArray2.getJSONArray(i5);
                            if (Pattern.compile(jSONArray.getString(i2)).matcher(webResourceRequest.getUrl().toString()).find()) {
                                return godel3.addAcsToJSFile(webResourceRequest, APIConstants.HTTP_REQUEST_TYPE_GET, jSONArray.getString(1), new JSONObject(), new JSONObject());
                            }
                            i5++;
                            godel3 = godel3;
                            i2 = i2;
                        } catch (Exception e4) {
                            e = e4;
                            godel = godel3;
                        }
                    }
                }
                return null;
            } catch (Exception e5) {
                e = e5;
            }
        } catch (Exception e6) {
            e = e6;
            godel = this;
        }
        exc = e;
        godel.sdkTracker.trackAndLogException(LOG_TAG, "action", "system", Labels.System.UTIL, "Exception while adding ACS to js file", exc);
        return null;
    }

    public void onBrowserReady(Activity activity, String str, String str2, String str3) {
        ExecutorManager.runOnMainThread(new a(this, activity, str3, str, str2, 0));
    }

    public WebResourceResponse shouldInterceptRequest(@NonNull String str) {
        try {
            JuspayServices juspayServices = this.juspayServices;
            String str2 = LOG_TAG;
            juspayServices.sdkDebug(str2, "Intercepted URL: " + str);
            if (URLUtil.isValidUrl(str) && isAcsToBeAddedToResource(new URL(str)) && !this.isRupaySupportedAdded) {
                URL url = new URL(str);
                this.juspayServices.sdkDebug(str2, "Intercepted URL and modified: " + str);
                setIsRupaySupportedAdded(true);
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(getAcsScript().getBytes(StandardCharsets.UTF_8));
                try {
                    SequenceInputStream sequenceInputStream = new SequenceInputStream(byteArrayInputStream, url.openStream());
                    try {
                        WebResourceResponse webResourceResponse = new WebResourceResponse("text/javascript", "utf-8", sequenceInputStream);
                        sequenceInputStream.close();
                        byteArrayInputStream.close();
                        return webResourceResponse;
                    } catch (Throwable th) {
                        try {
                            sequenceInputStream.close();
                            throw th;
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                            throw th;
                        }
                    }
                } catch (Throwable th3) {
                    try {
                        byteArrayInputStream.close();
                        throw th3;
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                        throw th3;
                    }
                }
            }
            WebResourceResponse webResourceResponseShouldExcludeResource = shouldExcludeResource(str);
            if (webResourceResponseShouldExcludeResource == null) {
                return null;
            }
            this.sdkTracker.trackAction("system", "info", Labels.System.UTIL, "url_excluded", str);
            return webResourceResponseShouldExcludeResource;
        } catch (Exception e2) {
            this.sdkTracker.trackAndLogException(LOG_TAG, "action", "system", Labels.System.UTIL, "Error while Caching Files", e2);
            return null;
        }
    }
}
