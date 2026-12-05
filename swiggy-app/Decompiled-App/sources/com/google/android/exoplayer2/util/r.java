package com.google.android.exoplayer2.util;

import android.content.Context;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.util.Base64;
import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.app.i0;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.ObservableBoolean;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.upstream.a0;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.util.Constants;
import java.lang.ref.WeakReference;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.p0;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.channels.BufferOverflow;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes3.dex */
public final class r implements com.google.android.exoplayer2.upstream.i, com.google.maps.android.compose.b, androidx.core.widget.h, in.swiggy.android.widget.commons.grid.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static r f19743e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static HandlerThread f19744f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static Handler f19745g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f19746a;
    public Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f19747c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f19748d;

    public r(in.swiggy.android.tejas.feature.listing.grid.transformer.v2.textbox.d dVar, in.swiggy.android.analytics.interfaces.a aVar, String str, int i2) {
        aVar.getClass();
        str.getClass();
        this.b = aVar;
        this.f19747c = str;
        this.f19746a = i2;
        this.f19748d = new ArrayList();
        Iterator it = dVar.getInfo().iterator();
        while (it.hasNext()) {
            ((ArrayList) this.f19748d).add(new in.swiggy.android.mxn.feature.home.textbox.b((in.swiggy.android.analytics.interfaces.a) this.b, (in.swiggy.android.tejas.feature.listing.grid.transformer.v2.textbox.h) it.next(), (String) this.f19747c, this.f19746a));
        }
    }

    public static void a(r rVar, int i2) {
        synchronized (rVar.f19748d) {
            try {
                if (rVar.f19746a == i2) {
                    return;
                }
                rVar.f19746a = i2;
                for (WeakReference weakReference : (CopyOnWriteArrayList) rVar.f19747c) {
                    com.google.android.exoplayer2.upstream.o oVar = (com.google.android.exoplayer2.upstream.o) weakReference.get();
                    if (oVar != null) {
                        oVar.a(i2);
                    } else {
                        ((CopyOnWriteArrayList) rVar.f19747c).remove(weakReference);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void b(SparseIntArray sparseIntArray, long j2) {
        if (sparseIntArray != null) {
            int i2 = (int) ((500000 + j2) / Constants.Network.MAX_PAYLOAD_SIZE);
            if (j2 >= 0) {
                sparseIntArray.put(i2, sparseIntArray.get(i2) + 1);
            }
        }
    }

    public String c(int i2, String str, long j2, long j3) {
        String[] strArr = (String[]) this.f19748d;
        StringBuilder sb = new StringBuilder();
        int i3 = 0;
        while (true) {
            int i4 = this.f19746a;
            String[] strArr2 = (String[]) this.b;
            if (i3 >= i4) {
                sb.append(strArr2[i4]);
                return sb.toString();
            }
            sb.append(strArr2[i3]);
            int i5 = ((int[]) this.f19747c)[i3];
            if (i5 == 1) {
                sb.append(str);
            } else if (i5 == 2) {
                sb.append(String.format(Locale.US, strArr[i3], Long.valueOf(j2)));
            } else if (i5 == 3) {
                sb.append(String.format(Locale.US, strArr[i3], Integer.valueOf(i2)));
            } else if (i5 == 4) {
                sb.append(String.format(Locale.US, strArr[i3], Long.valueOf(j3)));
            }
            i3++;
        }
    }

    @Override // com.google.android.exoplayer2.upstream.i
    public com.google.android.exoplayer2.upstream.j createDataSource() {
        a0 a0Var = (a0) this.f19748d;
        return e(a0Var != null ? a0Var.createDataSource() : null, this.f19746a);
    }

    public com.google.android.exoplayer2.upstream.cache.b e(com.google.android.exoplayer2.upstream.j jVar, int i2) {
        com.google.android.exoplayer2.upstream.cache.p pVar = (com.google.android.exoplayer2.upstream.cache.p) this.b;
        pVar.getClass();
        return new com.google.android.exoplayer2.upstream.cache.b(pVar, jVar, ((com.google.android.exoplayer2.upstream.w) this.f19747c).createDataSource(), jVar == null ? null : new com.google.android.exoplayer2.upstream.cache.a(pVar, 5242880L), i2);
    }

    @Override // com.google.maps.android.compose.b
    public void f() {
        kotlinx.coroutines.m mVar = (kotlinx.coroutines.m) this.b;
        kotlin.k kVar = Result.b;
        mVar.resumeWith(new Result.Failure(new CancellationException("Animation cancelled")));
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public int g() {
        return 0;
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public int h() {
        return 0;
    }

    public String i(in.swiggy.android.mndutils.n nVar, Uri uri, int i2) throws ParserException {
        String str = (String) this.f19748d;
        String str2 = (String) this.b;
        String str3 = (String) this.f19747c;
        int i3 = this.f19746a;
        if (i3 == 1) {
            String str4 = (String) nVar.b;
            String str5 = (String) nVar.f57224c;
            StringBuilder sb = new StringBuilder(com.appsflyer.internal.k.b(com.appsflyer.internal.k.b(1, str4), str5));
            sb.append(str4);
            sb.append(":");
            sb.append(str5);
            return Base64.encodeToString(sb.toString().getBytes(com.google.android.exoplayer2.source.rtsp.w.f18815g), 0);
        }
        if (i3 != 2) {
            throw new ParserException(null, new UnsupportedOperationException(), false, 4);
        }
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            String strG = com.google.android.exoplayer2.source.rtsp.x.g(i2);
            String str6 = (String) nVar.b;
            String str7 = (String) nVar.f57224c;
            StringBuilder sb2 = new StringBuilder(String.valueOf(str6).length() + 2 + str2.length() + String.valueOf(str7).length());
            sb2.append(str6);
            sb2.append(":");
            sb2.append(str2);
            sb2.append(":");
            sb2.append(str7);
            String string = sb2.toString();
            Charset charset = com.google.android.exoplayer2.source.rtsp.w.f18815g;
            String strN = x.N(messageDigest.digest(string.getBytes(charset)));
            String strValueOf = String.valueOf(uri);
            StringBuilder sb3 = new StringBuilder(strG.length() + 1 + strValueOf.length());
            sb3.append(strG);
            sb3.append(":");
            sb3.append(strValueOf);
            String strN2 = x.N(messageDigest.digest(sb3.toString().getBytes(charset)));
            StringBuilder sb4 = new StringBuilder(strN.length() + 2 + str3.length() + strN2.length());
            sb4.append(strN);
            sb4.append(":");
            sb4.append(str3);
            sb4.append(":");
            sb4.append(strN2);
            String strN3 = x.N(messageDigest.digest(sb4.toString().getBytes(charset)));
            if (str.isEmpty()) {
                return String.format(Locale.US, "Digest username=\"%s\", realm=\"%s\", nonce=\"%s\", uri=\"%s\", response=\"%s\"", (String) nVar.b, str2, str3, uri, strN3);
            }
            return String.format(Locale.US, "Digest username=\"%s\", realm=\"%s\", nonce=\"%s\", uri=\"%s\", response=\"%s\", opaque=\"%s\"", (String) nVar.b, str2, str3, uri, strN3, str);
        } catch (NoSuchAlgorithmException e2) {
            throw new ParserException(null, e2, false, 4);
        }
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public List j() {
        return (ArrayList) this.f19748d;
    }

    @Override // androidx.core.widget.h
    public void k(NestedScrollView nestedScrollView, int i2, int i3, int i4, int i5) {
        com.google.android.material.snackbar.e eVar = (com.google.android.material.snackbar.e) this.f19748d;
        nestedScrollView.getClass();
        View view = (View) this.b;
        if (view == null) {
            eVar.k(nestedScrollView, i2, i3, i4, i5);
            return;
        }
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        int[] iArr2 = new int[2];
        ((View) this.f19747c).getLocationInWindow(iArr2);
        eVar.k(nestedScrollView, i2, i3, iArr2[1], iArr[1] - this.f19746a);
    }

    public void l(String str, String str2, Exception exc) {
        if (((ConcurrentHashMap.KeySetView) this.f19748d).add(str)) {
            in.swiggy.android.commons.utils.w.l("DwDlsThemeColorProvider", exc);
            in.swiggy.android.dodigitalmenu.navigator.b bVar = (in.swiggy.android.dodigitalmenu.navigator.b) this.f19747c;
            Pair pair = new Pair(CLConstants.SHARED_PREFERENCE_ITEM_TOKEN, str);
            Pair pair2 = new Pair("theme_overlay_res", Integer.valueOf(this.f19746a));
            Pair pair3 = new Pair(AnalyticsAttribute.APP_EXIT_REASON_ATTRIBUTE, str2);
            Pair pair4 = new Pair("exception_type", exc.getClass().getSimpleName());
            String message = exc.getMessage();
            if (message == null) {
                message = "";
            }
            bVar.invoke(p0.g(pair, pair2, pair3, pair4, new Pair("exception_message", message)));
        }
    }

    @Override // com.google.maps.android.compose.b
    public void n(com.google.android.gms.maps.g gVar) {
        kotlinx.coroutines.m mVar = (kotlinx.coroutines.m) this.b;
        if (gVar != null) {
            com.google.maps.android.compose.c.a((com.google.maps.android.compose.c) this.f19747c, gVar, (com.google.android.exoplayer2.text.pgs.c) this.f19748d, this.f19746a, mVar);
            return;
        }
        kotlin.k kVar = Result.b;
        mVar.resumeWith(new Result.Failure(new CancellationException("internal error; no GoogleMap available")));
        defpackage.e.f("internal error; no GoogleMap available to animate position");
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public int o() {
        return 0;
    }

    public r(in.swiggy.android.dynamicwidget.common.theme.a aVar, int i2, in.swiggy.android.dodigitalmenu.navigator.b bVar) {
        this.b = aVar;
        this.f19746a = i2;
        this.f19747c = bVar;
        this.f19748d = ConcurrentHashMap.newKeySet();
    }

    public /* synthetic */ r(int i2, Object obj, Object obj2, Object obj3) {
        this.b = obj;
        this.f19747c = obj2;
        this.f19748d = obj3;
        this.f19746a = i2;
    }

    public r(int i2, boolean z) {
        switch (i2) {
            case 9:
                this.f19746a = -1;
                this.f19747c = new ObservableBoolean(false);
                this.f19748d = new ObservableBoolean(false);
                break;
            default:
                this.f19747c = new com.google.android.exoplayer2.upstream.w();
                break;
        }
    }

    public r(int i2, String str, String str2, String str3) {
        this.f19746a = i2;
        this.b = str;
        this.f19747c = str2;
        this.f19748d = str3;
    }

    public r(Context context) {
        this.b = new Handler(Looper.getMainLooper());
        this.f19747c = new CopyOnWriteArrayList();
        this.f19748d = new Object();
        this.f19746a = 0;
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        context.registerReceiver(new i0(this, 2), intentFilter);
    }

    public r(int i2, CoroutineContext coroutineContext, BufferOverflow bufferOverflow, kotlinx.coroutines.flow.g gVar) {
        this.b = gVar;
        this.f19746a = i2;
        this.f19747c = bufferOverflow;
        this.f19748d = coroutineContext;
    }

    public r(int i2) {
        this.b = new SparseIntArray[9];
        this.f19747c = new ArrayList();
        this.f19748d = new androidx.core.app.i(this);
        this.f19746a = i2;
    }
}
