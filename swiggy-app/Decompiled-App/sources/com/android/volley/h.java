package com.android.volley;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.compose.material.f1;
import defpackage.w;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public abstract class h implements Comparable {
    private static final String DEFAULT_PARAMS_ENCODING = "UTF-8";
    private a mCacheEntry;
    private boolean mCanceled;
    private final int mDefaultTrafficStatsTag;
    private j mErrorListener;
    private final o mEventLog;
    private final Object mLock;
    private final int mMethod;
    private g mRequestCompleteListener;
    private i mRequestQueue;
    private boolean mResponseDelivered;
    private m mRetryPolicy;
    private Integer mSequence;
    private boolean mShouldCache;
    private boolean mShouldRetryConnectionErrors;
    private boolean mShouldRetryServerErrors;
    private Object mTag;
    private final String mUrl;

    public h(String str, j jVar) {
        Uri uri;
        String host;
        this.mEventLog = o.f14918c ? new o() : null;
        this.mLock = new Object();
        this.mShouldCache = true;
        int iHashCode = 0;
        this.mCanceled = false;
        this.mResponseDelivered = false;
        this.mShouldRetryServerErrors = false;
        this.mShouldRetryConnectionErrors = false;
        this.mCacheEntry = null;
        this.mMethod = 0;
        this.mUrl = str;
        this.mErrorListener = jVar;
        f1 f1Var = new f1(2);
        f1Var.b = 2500;
        setRetryPolicy(f1Var);
        if (!TextUtils.isEmpty(str) && (uri = Uri.parse(str)) != null && (host = uri.getHost()) != null) {
            iHashCode = host.hashCode();
        }
        this.mDefaultTrafficStatsTag = iHashCode;
    }

    public static byte[] a(String str, Map map) {
        StringBuilder sb = new StringBuilder();
        try {
            for (Map.Entry entry : map.entrySet()) {
                if (entry.getKey() == null || entry.getValue() == null) {
                    throw new IllegalArgumentException(String.format("Request#getParams() or Request#getPostParams() returned a map containing a null key or value: (%s, %s). All keys and values must be non-null.", entry.getKey(), entry.getValue()));
                }
                sb.append(URLEncoder.encode((String) entry.getKey(), str));
                sb.append('=');
                sb.append(URLEncoder.encode((String) entry.getValue(), str));
                sb.append('&');
            }
            return sb.toString().getBytes(str);
        } catch (UnsupportedEncodingException e2) {
            retrofit2.b.c(w.k("Encoding not supported: ", str), e2);
            return null;
        }
    }

    public void addMarker(String str) {
        if (o.f14918c) {
            this.mEventLog.a(Thread.currentThread().getId(), str);
        }
    }

    public void cancel() {
        synchronized (this.mLock) {
            this.mCanceled = true;
            this.mErrorListener = null;
        }
    }

    @Override // java.lang.Comparable
    public int compareTo(h hVar) {
        int iOrdinal;
        int iOrdinal2;
        Request$Priority priority = getPriority();
        Request$Priority priority2 = hVar.getPriority();
        if (priority == priority2) {
            iOrdinal = this.mSequence.intValue();
            iOrdinal2 = hVar.mSequence.intValue();
        } else {
            iOrdinal = priority2.ordinal();
            iOrdinal2 = priority.ordinal();
        }
        return iOrdinal - iOrdinal2;
    }

    public void deliverError(VolleyError volleyError) {
        j jVar;
        synchronized (this.mLock) {
            jVar = this.mErrorListener;
        }
        if (jVar != null) {
            jVar.g(volleyError);
        }
    }

    public abstract void deliverResponse(Object obj);

    public void finish(String str) {
        i iVar = this.mRequestQueue;
        if (iVar != null) {
            synchronized (iVar.b) {
                iVar.b.remove(this);
            }
            synchronized (iVar.f14911j) {
                Iterator it = iVar.f14911j.iterator();
                if (it.hasNext()) {
                    if (it.next() != null) {
                        throw new ClassCastException();
                    }
                    throw null;
                }
            }
            iVar.b();
        }
        if (o.f14918c) {
            long id = Thread.currentThread().getId();
            if (Looper.myLooper() != Looper.getMainLooper()) {
                new Handler(Looper.getMainLooper()).post(new f(id, this, str, 0));
            } else {
                this.mEventLog.a(id, str);
                this.mEventLog.b(toString());
            }
        }
    }

    public byte[] getBody() throws AuthFailureError {
        Map<String, String> params = getParams();
        if (params == null || params.size() <= 0) {
            return null;
        }
        return a(getParamsEncoding(), params);
    }

    public String getBodyContentType() {
        return "application/x-www-form-urlencoded; charset=" + getParamsEncoding();
    }

    public a getCacheEntry() {
        return this.mCacheEntry;
    }

    public String getCacheKey() {
        String url = getUrl();
        int method = getMethod();
        if (method == 0 || method == -1) {
            return url;
        }
        return Integer.toString(method) + '-' + url;
    }

    public j getErrorListener() {
        j jVar;
        synchronized (this.mLock) {
            jVar = this.mErrorListener;
        }
        return jVar;
    }

    public Map<String, String> getHeaders() throws AuthFailureError {
        return Collections.EMPTY_MAP;
    }

    public int getMethod() {
        return this.mMethod;
    }

    public Map<String, String> getParams() throws AuthFailureError {
        return null;
    }

    public String getParamsEncoding() {
        return "UTF-8";
    }

    @Deprecated
    public byte[] getPostBody() throws AuthFailureError {
        Map<String, String> postParams = getPostParams();
        if (postParams == null || postParams.size() <= 0) {
            return null;
        }
        return a(getPostParamsEncoding(), postParams);
    }

    @Deprecated
    public String getPostBodyContentType() {
        return getBodyContentType();
    }

    @Deprecated
    public Map<String, String> getPostParams() throws AuthFailureError {
        return getParams();
    }

    @Deprecated
    public String getPostParamsEncoding() {
        return getParamsEncoding();
    }

    public Request$Priority getPriority() {
        return Request$Priority.NORMAL;
    }

    public m getRetryPolicy() {
        return this.mRetryPolicy;
    }

    public final int getSequence() {
        Integer num = this.mSequence;
        if (num != null) {
            return num.intValue();
        }
        defpackage.e.f("getSequence called before setSequence");
        return 0;
    }

    public Object getTag() {
        return this.mTag;
    }

    public final int getTimeoutMs() {
        return ((f1) getRetryPolicy()).b;
    }

    public int getTrafficStatsTag() {
        return this.mDefaultTrafficStatsTag;
    }

    public String getUrl() {
        return this.mUrl;
    }

    public boolean hasHadResponseDelivered() {
        boolean z;
        synchronized (this.mLock) {
            z = this.mResponseDelivered;
        }
        return z;
    }

    public boolean isCanceled() {
        boolean z;
        synchronized (this.mLock) {
            z = this.mCanceled;
        }
        return z;
    }

    public void markDelivered() {
        synchronized (this.mLock) {
            this.mResponseDelivered = true;
        }
    }

    public void notifyListenerResponseNotUsable() {
        g gVar;
        synchronized (this.mLock) {
            gVar = this.mRequestCompleteListener;
        }
        if (gVar != null) {
            ((androidx.appcompat.view.f) gVar).U(this);
        }
    }

    public void notifyListenerResponseReceived(l lVar) {
        g gVar;
        List list;
        synchronized (this.mLock) {
            gVar = this.mRequestCompleteListener;
        }
        if (gVar != null) {
            androidx.appcompat.view.f fVar = (androidx.appcompat.view.f) gVar;
            a aVar = lVar.b;
            if (aVar != null) {
                if (aVar.f14882e >= System.currentTimeMillis()) {
                    String cacheKey = getCacheKey();
                    synchronized (fVar) {
                        list = (List) ((HashMap) fVar.b).remove(cacheKey);
                    }
                    if (list != null) {
                        if (p.f14920a) {
                            p.d("Releasing %d waiting requests for cacheKey=%s.", Integer.valueOf(list.size()), cacheKey);
                        }
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            ((com.airbnb.lottie.network.d) fVar.f369c).C((h) it.next(), lVar, null);
                        }
                        return;
                    }
                    return;
                }
            }
            fVar.U(this);
        }
    }

    public VolleyError parseNetworkError(VolleyError volleyError) {
        return volleyError;
    }

    public abstract l parseNetworkResponse(e eVar);

    public void sendEvent(int i2) {
        i iVar = this.mRequestQueue;
        if (iVar != null) {
            iVar.b();
        }
    }

    public h setCacheEntry(a aVar) {
        this.mCacheEntry = aVar;
        return this;
    }

    public void setNetworkRequestCompleteListener(g gVar) {
        synchronized (this.mLock) {
            this.mRequestCompleteListener = gVar;
        }
    }

    public h setRequestQueue(i iVar) {
        this.mRequestQueue = iVar;
        return this;
    }

    public h setRetryPolicy(m mVar) {
        this.mRetryPolicy = mVar;
        return this;
    }

    public final h setSequence(int i2) {
        this.mSequence = Integer.valueOf(i2);
        return this;
    }

    public final h setShouldCache(boolean z) {
        this.mShouldCache = z;
        return this;
    }

    public final h setShouldRetryConnectionErrors(boolean z) {
        this.mShouldRetryConnectionErrors = z;
        return this;
    }

    public final h setShouldRetryServerErrors(boolean z) {
        this.mShouldRetryServerErrors = z;
        return this;
    }

    public h setTag(Object obj) {
        this.mTag = obj;
        return this;
    }

    public final boolean shouldCache() {
        return this.mShouldCache;
    }

    public final boolean shouldRetryConnectionErrors() {
        return this.mShouldRetryConnectionErrors;
    }

    public final boolean shouldRetryServerErrors() {
        return this.mShouldRetryServerErrors;
    }

    public String toString() {
        String str = "0x" + Integer.toHexString(getTrafficStatsTag());
        StringBuilder sb = new StringBuilder();
        sb.append(isCanceled() ? "[X] " : "[ ] ");
        sb.append(getUrl());
        sb.append(" ");
        sb.append(str);
        sb.append(" ");
        sb.append(getPriority());
        sb.append(" ");
        sb.append(this.mSequence);
        return sb.toString();
    }
}
