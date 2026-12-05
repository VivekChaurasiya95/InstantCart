package androidx.appcompat.view;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Icon;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.Html;
import android.text.Spanned;
import android.util.DisplayMetrics;
import android.util.Pair;
import android.util.SparseArray;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import androidx.appcompat.app.d0;
import androidx.appcompat.app.v;
import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.d2;
import androidx.camera.camera2.internal.r2;
import androidx.camera.core.CameraControl$OperationCanceledException;
import androidx.camera.core.impl.Config$OptionPriority;
import androidx.collection.z0;
import androidx.compose.animation.i0;
import androidx.compose.animation.j0;
import androidx.compose.animation.k0;
import androidx.core.content.FileProvider;
import androidx.core.graphics.drawable.IconCompat;
import androidx.emoji2.text.t;
import androidx.emoji2.text.w;
import com.android.volley.p;
import com.google.android.exoplayer2.g1;
import com.google.android.exoplayer2.source.c0;
import com.google.android.exoplayer2.source.h0;
import com.google.android.exoplayer2.source.m1;
import com.google.android.exoplayer2.source.n0;
import com.google.android.exoplayer2.source.u;
import com.google.android.exoplayer2.util.x;
import com.google.android.gms.internal.measurement.zzrl;
import com.google.android.gms.measurement.internal.f1;
import com.google.common.collect.s1;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.moengage.pushbase.internal.CacheStrategy;
import com.moengage.pushbase.internal.r;
import com.newrelic.agent.android.instrumentation.BitmapFactoryInstrumentation;
import com.newrelic.agent.android.instrumentation.JSONArrayInstrumentation;
import com.newrelic.agent.android.util.Constants;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import in.swiggy.address.v5.analytics.GpsState;
import in.swiggy.android.deeplinks.processor.EditReceiverDetailsProcessor;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.feature.address.model.Address;
import in.swiggy.koordinates.compass.core.dataModels.q;
import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.zip.ZipFile;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.q0;
import kotlinx.serialization.json.z;
import org.apache.commons.io.FilenameUtils;
import org.apache.commons.io.IOUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class f implements a, r2, com.android.volley.g, n0, com.google.android.exoplayer2.drm.d, com.google.android.play.core.splitcompat.d, com.google.android.play.core.splitinstall.internal.n, com.google.android.play.core.splitinstall.i {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static f f367f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f368a;
    public Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f369c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f370d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f371e;

    public f(Typeface typeface, androidx.emoji2.text.flatbuffer.b bVar) {
        int i2;
        int i3;
        int i4;
        int i5;
        this.f368a = 6;
        this.f371e = typeface;
        this.b = bVar;
        this.f370d = new t(1024);
        int iA = bVar.a(6);
        if (iA != 0) {
            int i6 = iA + bVar.f10567a;
            i2 = bVar.b.getInt(bVar.b.getInt(i6) + i6);
        } else {
            i2 = 0;
        }
        this.f369c = new char[i2 * 2];
        int iA2 = bVar.a(6);
        if (iA2 != 0) {
            int i7 = iA2 + bVar.f10567a;
            i3 = bVar.b.getInt(bVar.b.getInt(i7) + i7);
        } else {
            i3 = 0;
        }
        for (int i8 = 0; i8 < i3; i8++) {
            w wVar = new w(this, i8);
            androidx.emoji2.text.flatbuffer.a aVarB = wVar.b();
            int iA3 = aVarB.a(4);
            Character.toChars(iA3 != 0 ? aVarB.b.getInt(iA3 + aVarB.f10567a) : 0, (char[]) this.f369c, i8 * 2);
            androidx.emoji2.text.flatbuffer.a aVarB2 = wVar.b();
            int iA4 = aVarB2.a(16);
            if (iA4 != 0) {
                int i9 = iA4 + aVarB2.f10567a;
                i4 = aVarB2.b.getInt(aVarB2.b.getInt(i9) + i9);
            } else {
                i4 = 0;
            }
            in.swiggy.android.feature.logout.a.j(i4 > 0, "invalid metadata codepoint length");
            t tVar = (t) this.f370d;
            androidx.emoji2.text.flatbuffer.a aVarB3 = wVar.b();
            int iA5 = aVarB3.a(16);
            if (iA5 != 0) {
                int i10 = iA5 + aVarB3.f10567a;
                i5 = aVarB3.b.getInt(aVarB3.b.getInt(i10) + i10);
            } else {
                i5 = 0;
            }
            tVar.a(wVar, 0, i5 - 1);
        }
    }

    public static String B(String str) {
        str.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        return com.swiggy.gandalf.widgets.v2.h.r(linkedHashMap);
    }

    public static f H() {
        if (f367f == null) {
            f367f = new f(17);
        }
        return f367f;
    }

    public static void W(long j2, HashMap map) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : map.entrySet()) {
            if (((Long) entry.getValue()).longValue() <= j2) {
                arrayList.add(entry.getKey());
            }
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            map.remove(arrayList.get(i2));
        }
    }

    public static void b0(f fVar, String str, String str2, String str3, int i2) {
        if ((i2 & 4) != 0) {
            str3 = null;
        }
        in.swiggy.android.analytics.interfaces.a aVar = (in.swiggy.android.analytics.interfaces.a) fVar.f371e;
        aVar.d(aVar.s("share-address-screen", str, str2, 9999, str3, null));
    }

    public static /* synthetic */ void c0(f fVar, String str, String str2, String str3, int i2) {
        if ((i2 & 4) != 0) {
            str3 = null;
        }
        fVar.a0(str, str2, str3, null);
    }

    public static void e0(f fVar, String str, String str2, String str3, int i2) {
        if ((i2 & 4) != 0) {
            str3 = null;
        }
        HashMap map = new HashMap();
        in.swiggy.android.analytics.interfaces.a aVar = (in.swiggy.android.analytics.interfaces.a) fVar.f371e;
        aVar.a(aVar.s("address-view-screen", str, str2, 9999, str3, map));
    }

    public static String z(Address address) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        com.moengage.core.internal.utils.f fVar = new com.moengage.core.internal.utils.f(8);
        in.swiggy.android.feature.logout.a.S(fVar, "id", address.getId());
        in.swiggy.android.feature.logout.a.R(fVar, "lat", Double.valueOf(address.getLatitude()));
        in.swiggy.android.feature.logout.a.R(fVar, "lng", Double.valueOf(address.getLongitude()));
        return com.swiggy.gandalf.widgets.v2.h.r(linkedHashMap);
    }

    public String A(String str) {
        Address addressN = str != null ? ((in.swiggy.android.repositories.saveablecontexts.f) ((in.swiggy.android.repositories.interfaces.a) ((f) this.f370d).b)).n(str) : null;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        com.moengage.core.internal.utils.f fVar = new com.moengage.core.internal.utils.f(8);
        in.swiggy.android.feature.logout.a.S(fVar, "id", addressN != null ? addressN.getId() : null);
        in.swiggy.android.feature.logout.a.R(fVar, "lat", addressN != null ? Double.valueOf(addressN.getLatitude()) : null);
        in.swiggy.android.feature.logout.a.R(fVar, "lng", addressN != null ? Double.valueOf(addressN.getLongitude()) : null);
        in.swiggy.android.feature.logout.a.R(fVar, "rank", com.facebook.appevents.codeless.i.o(addressN, (in.swiggy.koordinates.compass.core.b) this.b, (in.swiggy.android.repositories.saveablecontexts.g) this.f369c));
        return com.swiggy.gandalf.widgets.v2.h.r(linkedHashMap);
    }

    public String C() {
        in.swiggy.koordinates.compass.core.b bVar = (in.swiggy.koordinates.compass.core.b) this.b;
        bVar.getClass();
        in.swiggy.koordinates.compass.core.dataModels.j jVar = (in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) bVar).f85010f.getValue();
        in.swiggy.koordinates.core.e eVar = jVar.f84864a;
        q qVar = jVar.b;
        String str = qVar instanceof in.swiggy.koordinates.compass.core.dataModels.l ? ((in.swiggy.koordinates.compass.core.dataModels.l) qVar).f84868a : null;
        Double dValueOf = Double.valueOf(eVar.f85061a);
        Double dValueOf2 = Double.valueOf(eVar.b);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        com.moengage.core.internal.utils.f fVar = new com.moengage.core.internal.utils.f(8);
        in.swiggy.android.feature.logout.a.S(fVar, "id", str);
        in.swiggy.android.feature.logout.a.R(fVar, "lat", dValueOf);
        in.swiggy.android.feature.logout.a.R(fVar, "lng", dValueOf2);
        return com.swiggy.gandalf.widgets.v2.h.r(linkedHashMap);
    }

    public String D(in.swiggy.address.ui.addAddress.b bVar, in.swiggy.koordinates.core.e eVar) {
        String lowerCase;
        String strName;
        bVar.getClass();
        in.swiggy.address.v5.analytics.c cVarW = in.swiggy.android.orderdetails.utils.b.w((in.swiggy.koordinates.compass.core.b) this.f369c);
        GpsState gpsStateY = in.swiggy.android.orderdetails.utils.b.y(bVar);
        com.moengage.core.internal.utils.f fVar = new com.moengage.core.internal.utils.f(8);
        com.moengage.core.internal.utils.f fVar2 = new com.moengage.core.internal.utils.f(8);
        in.swiggy.android.feature.logout.a.S(fVar2, "id", cVarW.f28944a);
        in.swiggy.android.feature.logout.a.R(fVar2, "lat", cVarW.b);
        in.swiggy.android.feature.logout.a.R(fVar2, "lng", cVarW.f28945c);
        fVar.f("selectedAddress", fVar2.b());
        if (gpsStateY == null || (strName = gpsStateY.name()) == null) {
            lowerCase = null;
        } else {
            lowerCase = strName.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
        }
        in.swiggy.android.feature.logout.a.S(fVar, "gps_state", lowerCase);
        in.swiggy.android.feature.logout.a.R(fVar, "gps_lat", eVar != null ? Double.valueOf(eVar.f85061a) : null);
        in.swiggy.android.feature.logout.a.R(fVar, "gps_lng", eVar != null ? Double.valueOf(eVar.b) : null);
        return fVar.b().toString();
    }

    public String E() {
        in.swiggy.koordinates.compass.core.b bVar = (in.swiggy.koordinates.compass.core.b) this.f369c;
        bVar.getClass();
        q0 q0Var = ((in.swiggy.koordinates.compass.impl.c) bVar).f85010f;
        q qVar = ((in.swiggy.koordinates.compass.core.dataModels.j) q0Var.getValue()).b;
        String str = qVar instanceof in.swiggy.koordinates.compass.core.dataModels.l ? ((in.swiggy.koordinates.compass.core.dataModels.l) qVar).f84868a : null;
        LinkedList linkedListE = ((in.swiggy.android.repositories.saveablecontexts.f) ((in.swiggy.android.repositories.interfaces.a) this.b)).E();
        ArrayList arrayListB = ((in.swiggy.android.repositories.saveablecontexts.g) this.f370d).b(((in.swiggy.koordinates.compass.core.dataModels.j) q0Var.getValue()).f84864a, null, null);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        ArrayList arrayList = new ArrayList();
        for (Object obj : arrayListB) {
            if (!Intrinsics.e(((Address) obj).getId(), str)) {
                arrayList.add(obj);
            }
        }
        List listW0 = CollectionsKt.w0(arrayList, 5);
        int i2 = 0;
        if (listW0 != null) {
            int i3 = 0;
            for (Object obj2 : listW0) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    a0.p();
                    throw null;
                }
                Address address = (Address) obj2;
                String strI = androidx.camera.camera2.internal.l.i(i4, "Rank");
                com.moengage.core.internal.utils.f fVar = new com.moengage.core.internal.utils.f(8);
                in.swiggy.android.feature.logout.a.S(fVar, EditReceiverDetailsProcessor.KEY_ADDRESS_ID, address.getId());
                in.swiggy.android.feature.logout.a.R(fVar, "lat", Double.valueOf(address.getLatitude()));
                in.swiggy.android.feature.logout.a.R(fVar, "lng", Double.valueOf(address.getLongitude()));
                in.swiggy.android.feature.logout.a.R(fVar, "ars", address.getSortScore());
                i3 = i4;
            }
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        linkedListE.getClass();
        for (Object obj3 : CollectionsKt.w0(linkedListE, 3)) {
            int i5 = i2 + 1;
            if (i2 < 0) {
                a0.p();
                throw null;
            }
            in.swiggy.android.tejas.feature.google.googlereversegeocode.model.b bVar2 = (in.swiggy.android.tejas.feature.google.googlereversegeocode.model.b) obj3;
            String strValueOf = String.valueOf(i5);
            com.moengage.core.internal.utils.f fVar2 = new com.moengage.core.internal.utils.f(8);
            in.swiggy.android.feature.logout.a.S(fVar2, EntityTileTextContainer.TITLE, bVar2.m());
            in.swiggy.android.feature.logout.a.R(fVar2, "lat", Double.valueOf(bVar2.g()));
            in.swiggy.android.feature.logout.a.R(fVar2, "lng", Double.valueOf(bVar2.h()));
            z zVarB = fVar2.b();
            strValueOf.getClass();
            i2 = i5;
        }
        return com.swiggy.gandalf.widgets.v2.h.r(linkedHashMap);
    }

    public g F(b bVar) {
        ArrayList arrayList = (ArrayList) this.f370d;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            g gVar = (g) arrayList.get(i2);
            if (gVar != null && gVar.b == bVar) {
                return gVar;
            }
        }
        g gVar2 = new g((Context) this.f369c, bVar);
        arrayList.add(gVar2);
        return gVar2;
    }

    public float G() {
        ArrayList arrayList = (ArrayList) this.f370d;
        int size = arrayList.size();
        float f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        for (int i2 = 0; i2 < size; i2++) {
            com.robinhood.ticker.b bVar = (com.robinhood.ticker.b) arrayList.get(i2);
            bVar.a();
            f2 += bVar.f25419l;
        }
        return f2;
    }

    public String I() {
        String string = ((com.moengage.core.internal.model.database.a) this.f370d).f24296a.getString("PREF_LAST_SHOWN_CAMPAIGN_ID", "");
        return string == null ? "" : string;
    }

    public CopyOnWriteArrayList J() {
        return (CopyOnWriteArrayList) this.f370d;
    }

    public androidx.compose.animation.core.o K(androidx.compose.animation.core.o oVar, androidx.compose.animation.core.o oVar2) {
        if (((androidx.compose.animation.core.o) this.f371e) == null) {
            this.f371e = oVar.c();
        }
        androidx.compose.animation.core.o oVar3 = (androidx.compose.animation.core.o) this.f371e;
        String str = "targetVector";
        if (oVar3 == null) {
            Intrinsics.l("targetVector");
            throw null;
        }
        int iB = oVar3.b();
        int i2 = 0;
        while (true) {
            androidx.compose.animation.core.o oVar4 = (androidx.compose.animation.core.o) this.f371e;
            if (i2 >= iB) {
                String str2 = str;
                if (oVar4 != null) {
                    return oVar4;
                }
                Intrinsics.l(str2);
                throw null;
            }
            if (oVar4 == null) {
                Intrinsics.l(str);
                throw null;
            }
            v vVar = (v) this.b;
            float fA = oVar.a(i2);
            float fA2 = oVar2.a(i2);
            j0 j0Var = (j0) vVar.b;
            j0Var.getClass();
            float f2 = j0Var.b;
            float f3 = j0Var.f2801a;
            float[] fArr = androidx.compose.animation.d.f2701a;
            double dA = androidx.compose.animation.d.a(fA2, f3 * f2);
            double d2 = k0.f2802a;
            oVar4.e((Math.signum(fA2) * ((float) (Math.exp((d2 / (d2 - 1.0d)) * dA) * ((double) (f3 * f2))))) + fA, i2);
            i2++;
            str = str;
        }
    }

    public com.moengage.pushbase.model.d L(String str) {
        Throwable th;
        Cursor cursorM;
        com.moengage.core.internal.model.t tVar = (com.moengage.core.internal.model.t) this.b;
        com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.campaigns.core.internal.utils.a(str, 26, this), 7);
        try {
            cursorM = M(str);
            if (cursorM != null) {
                try {
                    if (cursorM.moveToFirst()) {
                        com.moengage.pushbase.model.d dVarC = ((com.airbnb.lottie.network.f) this.f371e).C(cursorM);
                        cursorM.close();
                        return dVarC;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        com.moengage.core.internal.logger.g.a(tVar.a(), 1, th, null, new com.moengage.pushbase.internal.repository.local.a(this, 9), 4);
                    } finally {
                        if (cursorM != null) {
                            cursorM.close();
                        }
                    }
                }
            }
            if (cursorM != null) {
                cursorM.close();
                return null;
            }
        } catch (Throwable th3) {
            th = th3;
            cursorM = null;
        }
        return null;
    }

    public Cursor M(String str) {
        com.moengage.core.internal.model.t tVar = (com.moengage.core.internal.model.t) this.b;
        com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.campaigns.core.internal.utils.a(str, 25, this), 7);
        try {
            return ((com.moengage.core.internal.model.database.a) this.f370d).b.b("PUSH_REPOST_CAMPAIGNS", new com.google.android.gms.cloudmessaging.l(new String[]{"campaign_payload"}, new androidx.work.impl.model.e(12, "campaign_id =? ", new String[]{str}), null, 0, 60));
        } catch (Exception e2) {
            com.moengage.core.internal.logger.g.a(tVar.a(), 1, e2, null, new com.moengage.pushbase.internal.repository.local.a(this, 7), 4);
            return null;
        }
    }

    public CopyOnWriteArrayList N() {
        return (CopyOnWriteArrayList) this.b;
    }

    public androidx.compose.animation.core.o O(long j2, androidx.compose.animation.core.o oVar, androidx.compose.animation.core.o oVar2) {
        if (((androidx.compose.animation.core.o) this.f370d) == null) {
            this.f370d = oVar.c();
        }
        androidx.compose.animation.core.o oVar3 = (androidx.compose.animation.core.o) this.f370d;
        if (oVar3 == null) {
            Intrinsics.l("velocityVector");
            throw null;
        }
        int iB = oVar3.b();
        int i2 = 0;
        while (true) {
            androidx.compose.animation.core.o oVar4 = (androidx.compose.animation.core.o) this.f370d;
            if (i2 >= iB) {
                if (oVar4 != null) {
                    return oVar4;
                }
                Intrinsics.l("velocityVector");
                throw null;
            }
            if (oVar4 == null) {
                Intrinsics.l("velocityVector");
                throw null;
            }
            v vVar = (v) this.b;
            oVar.getClass();
            float fA = oVar2.a(i2);
            long j3 = j2 / Constants.Network.MAX_PAYLOAD_SIZE;
            i0 i0VarA = ((j0) vVar.b).a(fA);
            long j4 = i0VarA.f2797c;
            oVar4.e((((Math.signum(i0VarA.f2796a) * androidx.compose.animation.d.b(j4 > 0 ? j3 / j4 : 1.0f).b) * i0VarA.b) / j4) * 1000.0f, i2);
            i2++;
        }
    }

    public boolean P(com.google.android.material.snackbar.f fVar) {
        com.google.android.material.snackbar.o oVar = (com.google.android.material.snackbar.o) this.f370d;
        return (oVar == null || fVar == null || oVar.f22428a.get() != fVar) ? false : true;
    }

    public synchronized boolean Q(com.android.volley.h hVar) {
        try {
            String cacheKey = hVar.getCacheKey();
            boolean zContainsKey = ((HashMap) this.b).containsKey(cacheKey);
            HashMap map = (HashMap) this.b;
            if (!zContainsKey) {
                map.put(cacheKey, null);
                hVar.setNetworkRequestCompleteListener(this);
                if (p.f14920a) {
                    p.b("new request, sending to network %s", cacheKey);
                }
                return false;
            }
            List arrayList = (List) map.get(cacheKey);
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
            hVar.addMarker("waiting-for-response");
            arrayList.add(hVar);
            ((HashMap) this.b).put(cacheKey, arrayList);
            if (p.f14920a) {
                p.b("Request for cacheKey=%s is in flight, putting on hold.", cacheKey);
            }
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }

    public boolean R(int i2, h0 h0Var) {
        androidx.camera.core.imagecapture.n nVar = (androidx.camera.core.imagecapture.n) this.f371e;
        g1 g1Var = (g1) this.b;
        h0 h0VarB = null;
        if (h0Var != null) {
            for (int i3 = 0; i3 < g1Var.f17820c.size(); i3++) {
                if (((h0) g1Var.f17820c.get(i3)).f18411d == h0Var.f18411d) {
                    h0VarB = h0Var.b(Pair.create(g1Var.b, h0Var.f18409a));
                    break;
                }
            }
            if (h0VarB == null) {
                return false;
            }
        }
        h0 h0Var2 = h0VarB;
        int i4 = i2 + g1Var.f17821d;
        com.android.volley.toolbox.d dVar = (com.android.volley.toolbox.d) this.f369c;
        if (dVar.f14933a != i4 || !x.a((h0) dVar.f14934c, h0Var2)) {
            this.f369c = new com.android.volley.toolbox.d((CopyOnWriteArrayList) ((com.android.volley.toolbox.d) nVar.f1377g).f14935d, i4, h0Var2, 0L);
        }
        androidx.compose.foundation.lazy.staggeredgrid.j jVar = (androidx.compose.foundation.lazy.staggeredgrid.j) this.f370d;
        if (jVar.f4173a == i4 && x.a((h0) jVar.b, h0Var2)) {
            return true;
        }
        this.f370d = new androidx.compose.foundation.lazy.staggeredgrid.j((CopyOnWriteArrayList) ((androidx.compose.foundation.lazy.staggeredgrid.j) nVar.f1378h).f4174c, i4, h0Var2);
        return true;
    }

    public boolean S(int i2, h0 h0Var) {
        h0 h0VarV;
        Object obj = this.b;
        com.google.android.exoplayer2.source.h hVar = (com.google.android.exoplayer2.source.h) this.f371e;
        if (h0Var != null) {
            h0VarV = hVar.v(obj, h0Var);
            if (h0VarV == null) {
                return false;
            }
        } else {
            h0VarV = null;
        }
        h0 h0Var2 = h0VarV;
        int iW = hVar.w(i2, obj);
        com.android.volley.toolbox.d dVar = (com.android.volley.toolbox.d) this.f369c;
        if (dVar.f14933a != iW || !x.a((h0) dVar.f14934c, h0Var2)) {
            this.f369c = new com.android.volley.toolbox.d((CopyOnWriteArrayList) hVar.f18147c.f14935d, iW, h0Var2, 0L);
        }
        androidx.compose.foundation.lazy.staggeredgrid.j jVar = (androidx.compose.foundation.lazy.staggeredgrid.j) this.f370d;
        if (jVar.f4173a == iW && x.a((h0) jVar.b, h0Var2)) {
            return true;
        }
        this.f370d = new androidx.compose.foundation.lazy.staggeredgrid.j((CopyOnWriteArrayList) hVar.f18148d.f4174c, iW, h0Var2);
        return true;
    }

    public c0 T(c0 c0Var) {
        com.google.android.exoplayer2.source.h hVar = (com.google.android.exoplayer2.source.h) this.f371e;
        long j2 = c0Var.f18188f;
        hVar.getClass();
        long j3 = c0Var.f18189g;
        return (j2 == c0Var.f18188f && j3 == j3) ? c0Var : new c0(c0Var.f18184a, c0Var.b, c0Var.f18185c, c0Var.f18186d, c0Var.f18187e, j2, j3);
    }

    public synchronized void U(com.android.volley.h hVar) {
        BlockingQueue blockingQueue;
        try {
            String cacheKey = hVar.getCacheKey();
            List list = (List) ((HashMap) this.b).remove(cacheKey);
            if (list != null && !list.isEmpty()) {
                if (p.f14920a) {
                    p.d("%d waiting requests for cacheKey=%s; resend to network", Integer.valueOf(list.size()), cacheKey);
                }
                com.android.volley.h hVar2 = (com.android.volley.h) list.remove(0);
                ((HashMap) this.b).put(cacheKey, list);
                hVar2.setNetworkRequestCompleteListener(this);
                if (((com.android.volley.b) this.f370d) != null && (blockingQueue = (BlockingQueue) this.f371e) != null) {
                    try {
                        blockingQueue.put(hVar2);
                    } catch (InterruptedException e2) {
                        p.c("Couldn't add request to queue. %s", e2.toString());
                        Thread.currentThread().interrupt();
                        com.android.volley.b bVar = (com.android.volley.b) this.f370d;
                        bVar.f14890e = true;
                        bVar.interrupt();
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public void V(com.google.android.material.snackbar.f fVar) {
        synchronized (this.b) {
            try {
                if (P(fVar)) {
                    com.google.android.material.snackbar.o oVar = (com.google.android.material.snackbar.o) this.f370d;
                    if (!oVar.f22429c) {
                        oVar.f22429c = true;
                        ((Handler) this.f369c).removeCallbacksAndMessages(oVar);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void X(com.google.android.material.snackbar.f fVar) {
        synchronized (this.b) {
            try {
                if (P(fVar)) {
                    com.google.android.material.snackbar.o oVar = (com.google.android.material.snackbar.o) this.f370d;
                    if (oVar.f22429c) {
                        oVar.f22429c = false;
                        Y(oVar);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void Y(com.google.android.material.snackbar.o oVar) {
        Handler handler = (Handler) this.f369c;
        int i2 = oVar.b;
        if (i2 == -2) {
            return;
        }
        if (i2 <= 0) {
            i2 = i2 == -1 ? 1500 : 2750;
        }
        handler.removeCallbacksAndMessages(oVar);
        handler.sendMessageDelayed(Message.obtain(handler, 0, oVar), i2);
    }

    public com.google.android.exoplayer2.source.dash.manifest.b Z(List list) {
        com.google.android.exoplayer2.source.dash.manifest.b bVar;
        HashMap map = (HashMap) this.f370d;
        ArrayList arrayListT = t(list);
        if (arrayListT.size() < 2) {
            return (com.google.android.exoplayer2.source.dash.manifest.b) s1.c(null, arrayListT);
        }
        Collections.sort(arrayListT, new d2(7));
        ArrayList arrayList = new ArrayList();
        int i2 = ((com.google.android.exoplayer2.source.dash.manifest.b) arrayListT.get(0)).f18329c;
        for (int i3 = 0; i3 < arrayListT.size(); i3++) {
            com.google.android.exoplayer2.source.dash.manifest.b bVar2 = (com.google.android.exoplayer2.source.dash.manifest.b) arrayListT.get(i3);
            if (i2 != bVar2.f18329c) {
                if (arrayList.size() != 1) {
                    break;
                }
                return (com.google.android.exoplayer2.source.dash.manifest.b) arrayListT.get(0);
            }
            arrayList.add(new Pair(bVar2.b, Integer.valueOf(bVar2.f18330d)));
        }
        com.google.android.exoplayer2.source.dash.manifest.b bVar3 = (com.google.android.exoplayer2.source.dash.manifest.b) map.get(arrayList);
        if (bVar3 != null) {
            return bVar3;
        }
        List listSubList = arrayListT.subList(0, arrayList.size());
        int i4 = 0;
        for (int i5 = 0; i5 < listSubList.size(); i5++) {
            i4 += ((com.google.android.exoplayer2.source.dash.manifest.b) listSubList.get(i5)).f18330d;
        }
        int iNextInt = ((Random) this.f371e).nextInt(i4);
        int i6 = 0;
        for (int i7 = 0; i7 < listSubList.size(); i7++) {
            bVar = (com.google.android.exoplayer2.source.dash.manifest.b) listSubList.get(i7);
            i6 += bVar.f18330d;
            if (iNextInt < i6) {
                map.put(arrayList, bVar);
                return bVar;
            }
        }
        bVar = (com.google.android.exoplayer2.source.dash.manifest.b) s1.d(listSubList);
        map.put(arrayList, bVar);
        return bVar;
    }

    @Override // androidx.camera.camera2.internal.r2
    public void a(TotalCaptureResult totalCaptureResult) {
        if (((androidx.concurrent.futures.j) this.f370d) != null) {
            CaptureRequest request = totalCaptureResult.getRequest();
            Rect rect = request == null ? null : (Rect) request.get(CaptureRequest.SCALER_CROP_REGION);
            Rect rect2 = (Rect) this.f371e;
            if (rect2 == null || !rect2.equals(rect)) {
                return;
            }
            ((androidx.concurrent.futures.j) this.f370d).b(null);
            this.f370d = null;
            this.f371e = null;
        }
    }

    public void a0(String str, String str2, String str3, Map map) {
        in.swiggy.android.analytics.interfaces.a aVar = (in.swiggy.android.analytics.interfaces.a) this.f371e;
        aVar.d(aVar.s("address-view-screen", str, str2, 9999, str3, map));
    }

    @Override // androidx.camera.camera2.internal.r2
    public void b(androidx.camera.camera2.impl.a aVar) {
        Rect rect = (Rect) this.f369c;
        if (rect != null) {
            aVar.e(CaptureRequest.SCALER_CROP_REGION, rect, Config$OptionPriority.REQUIRED);
        }
    }

    @Override // com.google.android.exoplayer2.source.n0
    public void c(int i2, h0 h0Var, c0 c0Var) {
        switch (this.f368a) {
            case 12:
                if (R(i2, h0Var)) {
                    ((com.android.volley.toolbox.d) this.f369c).c(c0Var);
                }
                break;
            default:
                if (S(i2, h0Var)) {
                    ((com.android.volley.toolbox.d) this.f369c).c(T(c0Var));
                }
                break;
        }
    }

    @Override // com.google.android.exoplayer2.source.n0
    public void d(int i2, h0 h0Var, u uVar, c0 c0Var) {
        switch (this.f368a) {
            case 12:
                if (R(i2, h0Var)) {
                    ((com.android.volley.toolbox.d) this.f369c).i(uVar, c0Var);
                }
                break;
            default:
                if (S(i2, h0Var)) {
                    ((com.android.volley.toolbox.d) this.f369c).i(uVar, T(c0Var));
                }
                break;
        }
    }

    public void d0(in.swiggy.address.ui.addAddress.b bVar, in.swiggy.koordinates.core.e eVar, Address address, String str) {
        bVar.getClass();
        a0("click-delete-dialog", D(bVar, eVar), z(address), androidx.compose.ui.unit.a.q(in.swiggy.android.tejas.commons.oldapi.utils.d.POP_SUBTYPE, str));
    }

    @Override // androidx.camera.camera2.internal.r2
    public void e(float f2, androidx.concurrent.futures.j jVar) {
        Rect rect = (Rect) ((androidx.camera.camera2.internal.compat.l) this.b).a(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE);
        rect.getClass();
        float fWidth = rect.width() / f2;
        float fHeight = rect.height() / f2;
        float fWidth2 = (rect.width() - fWidth) / 2.0f;
        float fHeight2 = (rect.height() - fHeight) / 2.0f;
        this.f369c = new Rect((int) fWidth2, (int) fHeight2, (int) (fWidth2 + fWidth), (int) (fHeight2 + fHeight));
        androidx.concurrent.futures.j jVar2 = (androidx.concurrent.futures.j) this.f370d;
        if (jVar2 != null) {
            jVar2.d(new CameraControl$OperationCanceledException("There is a new zoomRatio being set"));
        }
        this.f371e = (Rect) this.f369c;
        this.f370d = jVar;
    }

    @Override // com.google.android.play.core.splitcompat.d
    public void f(ZipFile zipFile, HashSet hashSet) {
        ((com.google.android.play.core.splitcompat.g) this.f371e).c((com.google.android.play.core.splitcompat.b) this.b, hashSet, new com.google.android.exoplayer2.text.pgs.c(this, 8));
    }

    public void f0(float f2) {
        ArrayList arrayList = (ArrayList) this.f370d;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            com.robinhood.ticker.b bVar = (com.robinhood.ticker.b) arrayList.get(i2);
            if (f2 == 1.0f) {
                bVar.f25410c = bVar.f25411d;
                bVar.o = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                bVar.p = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            }
            float f3 = bVar.b.f25421a;
            float fAbs = ((Math.abs(bVar.f25414g - bVar.f25413f) * f3) * f2) / f3;
            int i3 = (int) fAbs;
            float f4 = (1.0f - f2) * bVar.p;
            int i4 = bVar.q;
            bVar.f25416i = ((fAbs - i3) * f3 * i4) + f4;
            bVar.f25415h = (i3 * i4) + bVar.f25413f;
            bVar.f25417j = f3;
            float f5 = bVar.f25418k;
            bVar.f25419l = a1.a(bVar.f25420m, f5, f2, f5);
        }
    }

    @Override // androidx.appcompat.view.a
    public void g(b bVar) {
        ((ActionMode.Callback) this.b).onDestroyActionMode(F(bVar));
    }

    public void g0(androidx.core.app.z zVar) {
        Bitmap bitmapDecodeResource;
        com.moengage.pushbase.model.a aVar = ((com.moengage.pushbase.model.d) this.f370d).f24762j;
        com.moengage.core.internal.model.t tVar = (com.moengage.core.internal.model.t) this.b;
        com.moengage.core.internal.initialisation.d dVar = tVar.b;
        if (dVar.f().b.f23952f) {
            try {
                if (StringsKt.T(aVar.f24730i)) {
                    bitmapDecodeResource = null;
                } else {
                    bitmapDecodeResource = new in.swiggy.android.widget.horizontal.menu.item.compose.factory.a(tVar).B(aVar.f24730i, aVar.f24725d ? CacheStrategy.MEMORY : CacheStrategy.NONE);
                }
                if (bitmapDecodeResource == null && dVar.f().b.b != -1) {
                    bitmapDecodeResource = BitmapFactoryInstrumentation.decodeResource(((Context) this.f369c).getResources(), dVar.f().b.b, null);
                }
                if (bitmapDecodeResource != null) {
                    zVar.k(bitmapDecodeResource);
                }
            } catch (Throwable th) {
                com.moengage.core.internal.logger.g.a(tVar.a(), 1, th, null, new com.moengage.pushamp.internal.d(this, 21), 4);
            }
        }
    }

    @Override // com.google.android.exoplayer2.source.n0
    public void h(int i2, h0 h0Var, u uVar, c0 c0Var) {
        switch (this.f368a) {
            case 12:
                if (R(i2, h0Var)) {
                    ((com.android.volley.toolbox.d) this.f369c).q(uVar, c0Var);
                }
                break;
            default:
                if (S(i2, h0Var)) {
                    ((com.android.volley.toolbox.d) this.f369c).q(uVar, T(c0Var));
                }
                break;
        }
    }

    public void h0() {
        com.google.android.material.snackbar.o oVar = (com.google.android.material.snackbar.o) this.f371e;
        if (oVar != null) {
            this.f370d = oVar;
            this.f371e = null;
            com.google.android.material.snackbar.f fVar = (com.google.android.material.snackbar.f) oVar.f22428a.get();
            if (fVar == null) {
                this.f370d = null;
            } else {
                Handler handler = com.google.android.material.snackbar.l.q;
                handler.sendMessage(handler.obtainMessage(0, fVar.f22406a));
            }
        }
    }

    @Override // androidx.appcompat.view.a
    public boolean i(b bVar, Menu menu) {
        ActionMode.Callback callback = (ActionMode.Callback) this.b;
        g gVarF = F(bVar);
        z0 z0Var = (z0) this.f371e;
        Menu c0Var = (Menu) z0Var.get(menu);
        if (c0Var == null) {
            c0Var = new androidx.appcompat.view.menu.c0((Context) this.f369c, (androidx.appcompat.view.menu.n) menu);
            z0Var.put(menu, c0Var);
        }
        return callback.onCreateActionMode(gVarF, c0Var);
    }

    public long i0(com.moengage.pushbase.model.d dVar) {
        com.moengage.core.internal.model.t tVar = (com.moengage.core.internal.model.t) this.b;
        try {
            Context context = (Context) this.f369c;
            ((com.airbnb.lottie.network.f) this.f371e).getClass();
            String str = (String) dVar.f24753a;
            String str2 = dVar.f24762j.f24723a;
            Bundle bundle = (Bundle) dVar.f24754c;
            com.moengage.core.internal.model.database.entity.f fVar = new com.moengage.core.internal.model.database.entity.f(str, str2, bundle.getLong("MOE_MSG_RECEIVED_TIME"), d0.j(bundle), dVar.f24760h);
            tVar.getClass();
            return com.moengage.core.internal.h.f(context, tVar).H(fVar);
        } catch (Throwable th) {
            com.moengage.core.internal.logger.g.a(tVar.a(), 1, th, null, new com.moengage.pushbase.internal.repository.local.a(this, 13), 4);
            return -1L;
        }
    }

    @Override // androidx.camera.camera2.internal.r2
    public float j() {
        return 1.0f;
    }

    /* JADX WARN: Code duplicated, block: B:50:0x0102 A[Catch: NumberFormatException | JSONException -> 0x010e, NumberFormatException | JSONException -> 0x010e, TRY_LEAVE, TryCatch #0 {NumberFormatException | JSONException -> 0x010e, blocks: (B:9:0x002f, B:21:0x005b, B:21:0x005b, B:23:0x0063, B:23:0x0063, B:25:0x0069, B:25:0x0069, B:27:0x0073, B:27:0x0073, B:29:0x0085, B:29:0x0085, B:30:0x008e, B:30:0x008e, B:50:0x0102, B:50:0x0102, B:31:0x0093, B:31:0x0093, B:33:0x009b, B:33:0x009b, B:35:0x00a1, B:35:0x00a1, B:37:0x00ab, B:37:0x00ab, B:39:0x00bd, B:39:0x00bd, B:40:0x00c6, B:40:0x00c6, B:41:0x00ca, B:41:0x00ca, B:43:0x00d2, B:43:0x00d2, B:44:0x00da, B:44:0x00da, B:46:0x00e2, B:46:0x00e2, B:47:0x00ee, B:47:0x00ee, B:49:0x00f6, B:49:0x00f6), top: B:62:0x002f, outer: #1 }] */
    public Bundle j0() {
        com.google.android.gms.measurement.internal.q0 q0Var = (com.google.android.gms.measurement.internal.q0) this.f371e;
        f1 f1Var = (f1) q0Var.b;
        if (((Bundle) this.f370d) == null) {
            String string = q0Var.E().getString((String) this.b, null);
            if (string != null) {
                try {
                    Bundle bundle = new Bundle();
                    JSONArray jSONArray = new JSONArray(string);
                    for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                        try {
                            JSONObject jSONObject = jSONArray.getJSONObject(i2);
                            String string2 = jSONObject.getString("n");
                            String string3 = jSONObject.getString("t");
                            int iHashCode = string3.hashCode();
                            if (iHashCode != 100) {
                                if (iHashCode != 108) {
                                    if (iHashCode != 115) {
                                        if (iHashCode != 3352) {
                                            if (iHashCode != 3445 || !string3.equals("la")) {
                                                q0Var.zzj().f21443g.c("Unrecognized persisted bundle type. Type", string3);
                                            } else if (zzrl.zza() && f1Var.f21416g.I(null, com.google.android.gms.measurement.internal.t.G0)) {
                                                JSONArray jSONArray2 = new JSONArray(jSONObject.getString("v"));
                                                int length = jSONArray2.length();
                                                long[] jArr = new long[length];
                                                for (int i3 = 0; i3 < length; i3++) {
                                                    jArr[i3] = jSONArray2.optLong(i3);
                                                }
                                                bundle.putLongArray(string2, jArr);
                                            }
                                        } else if (!string3.equals("ia")) {
                                            q0Var.zzj().f21443g.c("Unrecognized persisted bundle type. Type", string3);
                                        } else if (zzrl.zza() && f1Var.f21416g.I(null, com.google.android.gms.measurement.internal.t.G0)) {
                                            JSONArray jSONArray3 = new JSONArray(jSONObject.getString("v"));
                                            int length2 = jSONArray3.length();
                                            int[] iArr = new int[length2];
                                            for (int i4 = 0; i4 < length2; i4++) {
                                                iArr[i4] = jSONArray3.optInt(i4);
                                            }
                                            bundle.putIntArray(string2, iArr);
                                        }
                                    } else if (string3.equals("s")) {
                                        bundle.putString(string2, jSONObject.getString("v"));
                                    } else {
                                        q0Var.zzj().f21443g.c("Unrecognized persisted bundle type. Type", string3);
                                    }
                                } else if (string3.equals("l")) {
                                    bundle.putLong(string2, Long.parseLong(jSONObject.getString("v")));
                                } else {
                                    q0Var.zzj().f21443g.c("Unrecognized persisted bundle type. Type", string3);
                                }
                            } else if (string3.equals(PayUAnalyticsConstant.PA_CT_DATA_PARAM)) {
                                bundle.putDouble(string2, Double.parseDouble(jSONObject.getString("v")));
                            } else {
                                q0Var.zzj().f21443g.c("Unrecognized persisted bundle type. Type", string3);
                            }
                        } catch (NumberFormatException | JSONException unused) {
                            q0Var.zzj().f21443g.b("Error reading value from SharedPreferences. Value dropped");
                        }
                    }
                    this.f370d = bundle;
                } catch (JSONException unused2) {
                    q0Var.zzj().f21443g.b("Error loading bundle from SharedPreferences. Values will be lost");
                }
            }
            if (((Bundle) this.f370d) == null) {
                this.f370d = (Bundle) this.f369c;
            }
        }
        return (Bundle) this.f370d;
    }

    @Override // androidx.appcompat.view.a
    public boolean k(b bVar, MenuItem menuItem) {
        return ((ActionMode.Callback) this.b).onActionItemClicked(F(bVar), new androidx.appcompat.view.menu.u((Context) this.f369c, (androidx.core.internal.view.a) menuItem));
    }

    public void k0(Bundle bundle) {
        com.google.android.gms.measurement.internal.q0 q0Var;
        Iterator<String> it;
        com.google.android.gms.measurement.internal.q0 q0Var2 = (com.google.android.gms.measurement.internal.q0) this.f371e;
        Bundle bundle2 = bundle == null ? new Bundle() : bundle;
        SharedPreferences.Editor editorEdit = q0Var2.E().edit();
        int size = bundle2.size();
        String str = (String) this.b;
        if (size == 0) {
            editorEdit.remove(str);
        } else {
            JSONArray jSONArray = new JSONArray();
            Iterator<String> it2 = bundle2.keySet().iterator();
            while (it2.hasNext()) {
                String next = it2.next();
                Object obj = bundle2.get(next);
                if (obj != null) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("n", next);
                        if (zzrl.zza()) {
                            q0Var = q0Var2;
                            try {
                                it = it2;
                                try {
                                    if (((f1) q0Var2.b).f21416g.I(null, com.google.android.gms.measurement.internal.t.G0)) {
                                        if (obj instanceof String) {
                                            jSONObject.put("v", String.valueOf(obj));
                                            jSONObject.put("t", "s");
                                        } else if (obj instanceof Long) {
                                            jSONObject.put("v", String.valueOf(obj));
                                            jSONObject.put("t", "l");
                                        } else if (obj instanceof int[]) {
                                            jSONObject.put("v", Arrays.toString((int[]) obj));
                                            jSONObject.put("t", "ia");
                                        } else if (obj instanceof long[]) {
                                            jSONObject.put("v", Arrays.toString((long[]) obj));
                                            jSONObject.put("t", "la");
                                        } else if (obj instanceof Double) {
                                            jSONObject.put("v", String.valueOf(obj));
                                            jSONObject.put("t", PayUAnalyticsConstant.PA_CT_DATA_PARAM);
                                        } else {
                                            q0Var.zzj().f21443g.c("Cannot serialize bundle value to SharedPreferences. Type", obj.getClass());
                                        }
                                        jSONArray.put(jSONObject);
                                    }
                                } catch (JSONException e2) {
                                    e = e2;
                                    q0Var.zzj().f21443g.c("Cannot serialize bundle value to SharedPreferences", e);
                                }
                            } catch (JSONException e3) {
                                e = e3;
                                it = it2;
                                q0Var.zzj().f21443g.c("Cannot serialize bundle value to SharedPreferences", e);
                                it2 = it;
                                q0Var2 = q0Var;
                            }
                            it2 = it;
                            q0Var2 = q0Var;
                        } else {
                            q0Var = q0Var2;
                            it = it2;
                        }
                        jSONObject.put("v", String.valueOf(obj));
                        if (obj instanceof String) {
                            jSONObject.put("t", "s");
                        } else if (obj instanceof Long) {
                            jSONObject.put("t", "l");
                        } else {
                            if (obj instanceof Double) {
                                jSONObject.put("t", PayUAnalyticsConstant.PA_CT_DATA_PARAM);
                            } else {
                                q0Var.zzj().f21443g.c("Cannot serialize bundle value to SharedPreferences. Type", obj.getClass());
                            }
                            it2 = it;
                            q0Var2 = q0Var;
                        }
                        jSONArray.put(jSONObject);
                    } catch (JSONException e4) {
                        e = e4;
                        q0Var = q0Var2;
                    }
                    it2 = it;
                    q0Var2 = q0Var;
                }
            }
            editorEdit.putString(str, JSONArrayInstrumentation.toString(jSONArray));
        }
        editorEdit.apply();
        this.f370d = bundle2;
    }

    @Override // androidx.camera.camera2.internal.r2
    public void l() {
        this.f371e = null;
        this.f369c = null;
        androidx.concurrent.futures.j jVar = (androidx.concurrent.futures.j) this.f370d;
        if (jVar != null) {
            jVar.d(new CameraControl$OperationCanceledException("Camera is not active."));
            this.f370d = null;
        }
    }

    @Override // com.google.android.exoplayer2.source.n0
    public void m(int i2, h0 h0Var, c0 c0Var) {
        switch (this.f368a) {
            case 12:
                if (R(i2, h0Var)) {
                    ((com.android.volley.toolbox.d) this.f369c).z(c0Var);
                }
                break;
            default:
                if (S(i2, h0Var)) {
                    ((com.android.volley.toolbox.d) this.f369c).z(T(c0Var));
                }
                break;
        }
    }

    @Override // androidx.camera.camera2.internal.r2
    public float n() {
        Float f2 = (Float) ((androidx.camera.camera2.internal.compat.l) this.b).a(CameraCharacteristics.SCALER_AVAILABLE_MAX_DIGITAL_ZOOM);
        if (f2 != null && f2.floatValue() >= 1.0f) {
            return f2.floatValue();
        }
        return 1.0f;
    }

    @Override // androidx.appcompat.view.a
    public boolean o(b bVar, Menu menu) {
        ActionMode.Callback callback = (ActionMode.Callback) this.b;
        g gVarF = F(bVar);
        z0 z0Var = (z0) this.f371e;
        Menu c0Var = (Menu) z0Var.get(menu);
        if (c0Var == null) {
            c0Var = new androidx.appcompat.view.menu.c0((Context) this.f369c, (androidx.appcompat.view.menu.n) menu);
            z0Var.put(menu, c0Var);
        }
        return callback.onPrepareActionMode(gVarF, c0Var);
    }

    @Override // androidx.camera.camera2.internal.r2
    public Rect p() {
        Rect rect = (Rect) this.f369c;
        if (rect != null) {
            return rect;
        }
        Rect rect2 = (Rect) ((androidx.camera.camera2.internal.compat.l) this.b).a(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE);
        rect2.getClass();
        return rect2;
    }

    @Override // com.google.android.exoplayer2.source.n0
    public void q(int i2, h0 h0Var, u uVar, c0 c0Var) {
        switch (this.f368a) {
            case 12:
                if (R(i2, h0Var)) {
                    ((com.android.volley.toolbox.d) this.f369c).l(uVar, c0Var);
                }
                break;
            default:
                if (S(i2, h0Var)) {
                    ((com.android.volley.toolbox.d) this.f369c).l(uVar, T(c0Var));
                }
                break;
        }
    }

    @Override // com.google.android.exoplayer2.source.n0
    public void r(int i2, h0 h0Var, u uVar, c0 c0Var, IOException iOException, boolean z) {
        switch (this.f368a) {
            case 12:
                if (R(i2, h0Var)) {
                    ((com.android.volley.toolbox.d) this.f369c).o(uVar, c0Var, iOException, z);
                }
                break;
            default:
                if (S(i2, h0Var)) {
                    ((com.android.volley.toolbox.d) this.f369c).o(uVar, T(c0Var), iOException, z);
                }
                break;
        }
    }

    public void s(androidx.core.app.z zVar) {
        com.moengage.core.internal.logger.g.a(((com.moengage.core.internal.model.t) this.b).a(), 0, null, null, new com.moengage.pushamp.internal.d(this, 20), 7);
        androidx.core.app.x xVar = new androidx.core.app.x(false);
        com.moengage.pushbase.internal.model.e eVar = (com.moengage.pushbase.internal.model.e) this.f371e;
        xVar.b = androidx.core.app.z.d(eVar.f24702a);
        xVar.f9683f = androidx.core.app.z.d(eVar.b);
        CharSequence charSequence = eVar.f24703c;
        if (!StringsKt.T(charSequence)) {
            xVar.f9666c = androidx.core.app.z.d(charSequence);
            xVar.f9667d = true;
        }
        zVar.p(xVar);
    }

    public ArrayList t(List list) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        HashMap map = (HashMap) this.b;
        W(jElapsedRealtime, map);
        HashMap map2 = (HashMap) this.f369c;
        W(jElapsedRealtime, map2);
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < list.size(); i2++) {
            com.google.android.exoplayer2.source.dash.manifest.b bVar = (com.google.android.exoplayer2.source.dash.manifest.b) list.get(i2);
            if (!map.containsKey(bVar.b) && !map2.containsKey(Integer.valueOf(bVar.f18329c))) {
                arrayList.add(bVar);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:55:0x0202  */
    /* JADX WARN: Code duplicated, block: B:84:0x02a0  */
    /* JADX WARN: Code duplicated, block: B:86:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:87:0x02c9  */
    public void u(androidx.core.app.z zVar) {
        androidx.core.app.w wVar;
        int i2;
        File fileN;
        Context context = (Context) this.f369c;
        com.moengage.core.internal.model.t tVar = (com.moengage.core.internal.model.t) this.b;
        context.getClass();
        com.google.android.gms.measurement.internal.v vVar = new com.google.android.gms.measurement.internal.v(22);
        com.moengage.pushbase.model.d dVar = (com.moengage.pushbase.model.d) this.f370d;
        com.moengage.pushbase.internal.model.e eVar = (com.moengage.pushbase.internal.model.e) this.f371e;
        eVar.getClass();
        com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.pushamp.internal.d(vVar, 7), 7);
        String str = dVar.f24763k;
        String str2 = dVar.f24758f;
        androidx.core.app.w wVar2 = null;
        wVar2 = null;
        if (str == null || StringsKt.T(str)) {
            com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.pushamp.internal.d(vVar, 11), 7);
        } else {
            int i3 = Build.VERSION.SDK_INT;
            if (i3 < 34) {
                com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.pushamp.internal.d(vVar, 12), 7);
            } else {
                Map map = (Map) tVar.b().f24497e.f22758c;
                com.facebook.appevents.internal.e.n();
                String str3 = Build.MANUFACTURER;
                Locale locale = Locale.ROOT;
                String upperCase = str3.toUpperCase(locale);
                upperCase.getClass();
                Integer num = (Integer) map.get(upperCase);
                int i4 = 0;
                com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new r(upperCase, i3, map, i4), 7);
                if ((num != null && num.intValue() == -1) || (num != null && i3 < num.intValue())) {
                    com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.pushamp.internal.d(vVar, 13), 7);
                } else {
                    try {
                        if (!StringsKt.T(str)) {
                            new URL(str).toURI();
                            String path = new URL(str).getPath();
                            path.getClass();
                            String lowerCase = path.toLowerCase(locale);
                            lowerCase.getClass();
                            if (!kotlin.text.x.p(lowerCase, ".gif", false)) {
                                String lowerCase2 = path.toLowerCase(locale);
                                lowerCase2.getClass();
                                if (kotlin.text.x.p(lowerCase2, ".webp", false)) {
                                }
                            }
                            in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a aVar = new in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a(context, tVar);
                            String str4 = (String) dVar.f24753a;
                            try {
                                String str5 = com.moengage.core.internal.utils.d.m(str) + FilenameUtils.EXTENSION_SEPARATOR + (kotlin.text.x.p(str, ".gif", false) ? "gif" : "webp");
                                if (aVar.G(str4, str5)) {
                                    fileN = new File(((String) aVar.f73383c) + IOUtils.DIR_SEPARATOR_UNIX + str4, str5);
                                } else {
                                    fileN = in.swiggy.android.swiggylynx.utils.f.n(context, tVar, str, str4, str5);
                                }
                            } catch (Throwable th) {
                                com.moengage.core.internal.logger.g.a(tVar.a(), 1, th, null, new com.google.accompanist.drawablepainter.a(18, vVar, th), 4);
                                fileN = null;
                            }
                            if (fileN == null) {
                                com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.pushamp.internal.d(vVar, 14), 7);
                            } else {
                                Uri uriForFile = FileProvider.getUriForFile(context, context.getPackageName() + ".moengage.provider", fileN);
                                com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.pushbase.internal.a(vVar, dVar, i4), 7);
                                wVar = new androidx.core.app.w();
                                wVar.f9675e = IconCompat.b(Icon.createWithFilePath(uriForFile.toString()));
                                com.moengage.campaigns.core.model.c cVar = dVar.f24765m;
                                wVar.f9678h = cVar != null ? cVar.f23919a : null;
                            }
                            if (wVar == null) {
                                if (str2 != null || StringsKt.T(str2)) {
                                    com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.pushamp.internal.d(vVar, 9), 7);
                                } else {
                                    Bitmap bitmapO = in.swiggy.android.swiggylynx.utils.f.o(tVar.b.d().f23938d, str2);
                                    if (Build.VERSION.SDK_INT <= 30) {
                                        if (bitmapO == null) {
                                            bitmapO = null;
                                        } else if (bitmapO.getWidth() > bitmapO.getHeight()) {
                                            DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
                                            try {
                                                i2 = 1;
                                                try {
                                                    bitmapO = Bitmap.createScaledBitmap(bitmapO, displayMetrics.widthPixels, (bitmapO.getHeight() * displayMetrics.widthPixels) / bitmapO.getWidth(), true);
                                                } catch (Throwable th2) {
                                                    th = th2;
                                                    Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
                                                    com.moengage.firebase.a.q(i2, th, null, new com.moengage.pushbase.internal.p(4), 4);
                                                }
                                            } catch (Throwable th3) {
                                                th = th3;
                                                i2 = 1;
                                            }
                                        }
                                    }
                                    if (bitmapO == null) {
                                        com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.pushamp.internal.d(10), 7);
                                    } else {
                                        com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.pushbase.internal.a(dVar, 1), 7);
                                        androidx.core.app.w wVar3 = new androidx.core.app.w();
                                        wVar3.f9675e = IconCompat.d(bitmapO);
                                        if (Build.VERSION.SDK_INT >= 31) {
                                            com.moengage.campaigns.core.model.c cVar2 = dVar.f24764l;
                                            wVar3.f9678h = cVar2 != null ? cVar2.f23919a : null;
                                        }
                                        wVar2 = wVar3;
                                    }
                                }
                                if (wVar2 == null) {
                                    com.moengage.core.internal.logger.g.a(tVar.a(), 3, null, null, new com.moengage.pushamp.internal.d(vVar, 8), 6);
                                    return;
                                }
                                wVar = wVar2;
                            }
                            wVar.b = androidx.core.app.z.d(eVar.f24702a);
                            wVar.f9666c = androidx.core.app.z.d(eVar.b);
                            wVar.f9667d = true;
                            zVar.p(wVar);
                        }
                    } catch (Throwable th4) {
                        Lazy lazy2 = com.moengage.core.internal.logger.g.f24176c;
                        com.moengage.firebase.a.q(1, th4, null, new com.moengage.pushbase.internal.p(3), 4);
                    }
                    com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.pushbase.internal.a(vVar, dVar, 2), 7);
                }
            }
        }
        wVar = null;
        if (wVar == null) {
            if (str2 != null) {
                com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.pushamp.internal.d(vVar, 9), 7);
            } else {
                com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.pushamp.internal.d(vVar, 9), 7);
            }
            if (wVar2 == null) {
                com.moengage.core.internal.logger.g.a(tVar.a(), 3, null, null, new com.moengage.pushamp.internal.d(vVar, 8), 6);
                return;
            }
            wVar = wVar2;
        }
        wVar.b = androidx.core.app.z.d(eVar.f24702a);
        wVar.f9666c = androidx.core.app.z.d(eVar.b);
        wVar.f9667d = true;
        zVar.p(wVar);
    }

    public boolean v(com.google.android.material.snackbar.o oVar, int i2) {
        com.google.android.material.snackbar.f fVar = (com.google.android.material.snackbar.f) oVar.f22428a.get();
        if (fVar == null) {
            return false;
        }
        ((Handler) this.f369c).removeCallbacksAndMessages(oVar);
        Handler handler = com.google.android.material.snackbar.l.q;
        handler.sendMessage(handler.obtainMessage(1, i2, 0, fVar.f22406a));
        return true;
    }

    public void w(Object obj, ArrayList arrayList, HashSet hashSet) {
        if (arrayList.contains(obj)) {
            return;
        }
        if (hashSet.contains(obj)) {
            kotlinx.io.a.s("This graph contains cyclic dependencies");
            return;
        }
        hashSet.add(obj);
        ArrayList arrayList2 = (ArrayList) ((z0) this.f371e).get(obj);
        if (arrayList2 != null) {
            int size = arrayList2.size();
            for (int i2 = 0; i2 < size; i2++) {
                w(arrayList2.get(i2), arrayList, hashSet);
            }
        }
        hashSet.remove(obj);
        arrayList.add(obj);
    }

    public boolean x(String str) {
        Cursor cursorB = null;
        try {
            if (!StringsKt.T(str)) {
                cursorB = ((com.moengage.core.internal.model.database.a) this.f370d).b.b("MESSAGES", new com.google.android.gms.cloudmessaging.l(new String[]{FirebaseAnalytics.Param.CAMPAIGN_ID}, new androidx.work.impl.model.e(12, "campaign_id = ? ", new String[]{str}), null, 0, 60));
                if (cursorB != null && cursorB.moveToFirst()) {
                    cursorB.close();
                    return true;
                }
                if (cursorB != null) {
                    cursorB.close();
                    return false;
                }
            }
        } catch (Throwable th) {
            try {
                com.moengage.core.internal.logger.g.a(((com.moengage.core.internal.model.t) this.b).a(), 1, th, null, new com.moengage.pushbase.internal.repository.local.a(this, 8), 4);
            } finally {
                if (cursorB != null) {
                    cursorB.close();
                }
            }
        }
        return false;
    }

    public boolean y(String str) {
        Cursor cursorB = null;
        try {
            if (!StringsKt.T(str)) {
                cursorB = ((com.moengage.core.internal.model.database.a) this.f370d).b.b("PUSH_REPOST_CAMPAIGNS", new com.google.android.gms.cloudmessaging.l(new String[]{FirebaseAnalytics.Param.CAMPAIGN_ID}, new androidx.work.impl.model.e(12, "campaign_id =? ", new String[]{str}), null, 0, 60));
                if (cursorB != null && cursorB.moveToFirst()) {
                    cursorB.close();
                    return true;
                }
                if (cursorB != null) {
                    cursorB.close();
                    return false;
                }
            }
        } catch (Throwable th) {
            try {
                com.moengage.core.internal.logger.g.a(((com.moengage.core.internal.model.t) this.b).a(), 1, th, null, new com.moengage.pushbase.internal.repository.local.a(this, 14), 4);
            } finally {
                if (cursorB != null) {
                    cursorB.close();
                }
            }
        }
        return false;
    }

    @Override // com.google.android.play.core.splitinstall.internal.n
    /* JADX INFO: renamed from: zza */
    public Object mo238zza() {
        switch (this.f368a) {
            case 20:
                return new com.google.android.play.core.splitinstall.testing.a(((com.amazon.android.apay.commonlibrary.browsinglib.browsing.c) ((com.google.android.exoplayer2.text.pgs.c) this.b).b).f14618a, (File) ((com.google.android.play.core.splitinstall.internal.n) this.f369c).mo238zza(), (com.google.android.play.core.splitinstall.n) ((com.google.android.play.core.splitinstall.internal.n) this.f370d).mo238zza(), com.google.android.play.core.splitinstall.internal.m.a((com.google.android.material.internal.l) this.f371e));
            default:
                return new com.google.android.play.core.splitinstall.c((com.google.android.play.core.splitinstall.f) ((com.google.android.play.core.splitinstall.internal.n) this.b).mo238zza(), (com.google.android.play.core.splitinstall.p) ((com.google.android.play.core.splitinstall.internal.n) this.f369c).mo238zza(), (com.google.android.play.core.splitinstall.n) ((com.google.android.play.core.splitinstall.internal.n) this.f370d).mo238zza(), (com.google.android.play.core.splitinstall.h) ((com.google.android.play.core.splitinstall.internal.n) this.f371e).mo238zza());
        }
    }

    @Override // com.google.android.play.core.splitinstall.i
    public void zzb(int i2) {
        com.google.android.play.core.splitinstall.p pVar = (com.google.android.play.core.splitinstall.p) this.f371e;
        pVar.f22834g.post(new com.github.chrisbanes.photoview.m(pVar, (com.google.android.play.core.splitinstall.b) this.b, 6, i2));
    }

    @Override // com.google.android.play.core.splitinstall.i
    public void zzc() {
        Intent intent = (Intent) this.f370d;
        if (intent.getBooleanExtra("triggered_from_app_after_verification", false)) {
            ((com.google.android.play.core.splitinstall.p) this.f371e).f22810a.b("Splits copied and verified more than once.", new Object[0]);
        } else {
            intent.putExtra("triggered_from_app_after_verification", true);
            ((Context) this.f369c).sendBroadcast(intent);
        }
    }

    @Override // com.google.android.play.core.splitinstall.i
    /* JADX INFO: renamed from: zza, reason: collision with other method in class */
    public void mo0zza() {
        com.google.android.play.core.splitinstall.p pVar = (com.google.android.play.core.splitinstall.p) this.f371e;
        pVar.f22834g.post(new com.github.chrisbanes.photoview.m(pVar, (com.google.android.play.core.splitinstall.b) this.b, 5, 0));
    }

    public f(com.google.android.play.core.splitcompat.g gVar, com.google.android.play.core.splitcompat.b bVar, HashSet hashSet, AtomicBoolean atomicBoolean) {
        this.f368a = 19;
        this.f371e = gVar;
        this.b = bVar;
        this.f369c = hashSet;
        this.f370d = atomicBoolean;
    }

    public f(com.google.android.play.core.splitinstall.p pVar, com.google.android.play.core.splitinstall.b bVar, Intent intent, Context context) {
        this.f368a = 22;
        this.f371e = pVar;
        this.b = bVar;
        this.f370d = intent;
        this.f369c = context;
    }

    public /* synthetic */ f(Object obj, Object obj2, Object obj3, Object obj4, int i2) {
        this.f368a = i2;
        this.b = obj;
        this.f369c = obj2;
        this.f370d = obj3;
        this.f371e = obj4;
    }

    public f(in.swiggy.android.repositories.interfaces.a aVar, in.swiggy.koordinates.compass.core.b bVar, in.swiggy.android.repositories.saveablecontexts.g gVar, in.swiggy.android.swiggylocation.base.a aVar2) {
        this.f368a = 28;
        aVar.getClass();
        bVar.getClass();
        gVar.getClass();
        aVar2.getClass();
        this.b = aVar;
        this.f369c = bVar;
        this.f370d = gVar;
        this.f371e = aVar2;
    }

    public f(in.swiggy.koordinates.compass.core.b bVar, in.swiggy.android.repositories.saveablecontexts.g gVar, f fVar, in.swiggy.android.analytics.interfaces.a aVar) {
        this.f368a = 27;
        bVar.getClass();
        gVar.getClass();
        aVar.getClass();
        this.b = bVar;
        this.f369c = gVar;
        this.f370d = fVar;
        this.f371e = aVar;
    }

    public f(in.swiggy.android.repositories.interfaces.a aVar, in.swiggy.koordinates.compass.core.b bVar, in.swiggy.android.repositories.saveablecontexts.g gVar, in.swiggy.android.analytics.interfaces.a aVar2) {
        this.f368a = 29;
        aVar.getClass();
        bVar.getClass();
        gVar.getClass();
        aVar2.getClass();
        this.b = aVar;
        this.f369c = bVar;
        this.f370d = gVar;
        this.f371e = aVar2;
    }

    public f(ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4) {
        this.f368a = 8;
        this.f370d = arrayList;
        this.b = arrayList2;
        this.f369c = arrayList3;
        this.f371e = arrayList4;
    }

    public f(int i2) {
        this.f368a = i2;
        switch (i2) {
            case 7:
                this.b = new androidx.collection.g(0);
                this.f369c = new SparseArray();
                this.f370d = new androidx.collection.u((Object) null);
                this.f371e = new androidx.collection.g(0);
                break;
            case 15:
                Random random = new Random();
                this.f370d = new HashMap();
                this.f371e = random;
                this.b = new HashMap();
                this.f369c = new HashMap();
                break;
            case 17:
                this.b = new Object();
                this.f369c = new Handler(Looper.getMainLooper(), new androidx.asynclayoutinflater.view.a(this, 2));
                break;
            case 26:
                this.b = new CopyOnWriteArrayList();
                this.f369c = new CopyOnWriteArrayList();
                this.f370d = new CopyOnWriteArrayList();
                this.f371e = new CopyOnWriteArrayList();
                break;
            default:
                this.b = new androidx.constraintlayout.core.e(10);
                this.f371e = new z0(0);
                this.f370d = new ArrayList();
                this.f369c = new HashSet();
                break;
        }
    }

    public f(androidx.camera.camera2.internal.compat.l lVar) {
        this.f368a = 1;
        this.f369c = null;
        this.f371e = null;
        this.b = lVar;
    }

    public f(com.robinhood.ticker.c cVar) {
        this.f368a = 25;
        this.f370d = new ArrayList();
        this.b = cVar;
    }

    public f(Context context, com.moengage.core.internal.model.t tVar) {
        this.f368a = 24;
        tVar.getClass();
        this.f369c = context;
        this.b = tVar;
        this.f370d = com.moengage.core.internal.storage.h.b(context, tVar);
        this.f371e = new com.airbnb.lottie.network.f(context, tVar);
    }

    public f(Context context, com.moengage.pushbase.model.d dVar, com.moengage.core.internal.model.t tVar) {
        com.moengage.pushbase.internal.model.e eVar;
        CharSequence charSequenceFromHtml;
        this.f368a = 23;
        context.getClass();
        this.f369c = context;
        this.b = tVar;
        this.f370d = dVar;
        com.moengage.pushbase.model.a aVar = dVar.f24762j;
        com.moengage.pushbase.model.e eVar2 = dVar.f24757e;
        if (!aVar.f24725d && !aVar.f24731j) {
            eVar = new com.moengage.pushbase.internal.model.e(eVar2.b, eVar2.f24767c, eVar2.f24768d);
        } else {
            String str = eVar2.b;
            String str2 = eVar2.f24768d;
            Spanned spannedFromHtml = Html.fromHtml(str, 63);
            spannedFromHtml.getClass();
            Spanned spannedFromHtml2 = Html.fromHtml(eVar2.f24767c, 63);
            spannedFromHtml2.getClass();
            if (str2 != null && !StringsKt.T(str2)) {
                charSequenceFromHtml = Html.fromHtml(str2, 63);
                charSequenceFromHtml.getClass();
            } else {
                charSequenceFromHtml = "";
            }
            eVar = new com.moengage.pushbase.internal.model.e(spannedFromHtml, spannedFromHtml2, charSequenceFromHtml);
        }
        this.f371e = eVar;
    }

    public f(com.android.volley.b bVar, BlockingQueue blockingQueue, com.airbnb.lottie.network.d dVar) {
        this.f368a = 10;
        this.b = new HashMap();
        this.f369c = dVar;
        this.f370d = bVar;
        this.f371e = blockingQueue;
    }

    public /* synthetic */ f(int i2, boolean z) {
        this.f368a = i2;
    }

    public f(com.google.android.gms.measurement.internal.q0 q0Var, String str) {
        this.f368a = 16;
        this.f371e = q0Var;
        com.google.android.gms.common.internal.c0.f(str);
        this.b = str;
        this.f369c = new Bundle();
    }

    public f(v vVar) {
        this.f368a = 4;
        this.b = vVar;
    }

    public f(Context context, ActionMode.Callback callback) {
        this.f368a = 0;
        this.f369c = context;
        this.b = callback;
        this.f370d = new ArrayList();
        this.f371e = new z0(0);
    }

    public f(com.google.android.exoplayer2.source.h hVar, Object obj) {
        this.f368a = 13;
        this.f371e = hVar;
        this.f369c = hVar.g(null);
        this.f370d = new androidx.compose.foundation.lazy.staggeredgrid.j((CopyOnWriteArrayList) hVar.f18148d.f4174c, 0, (h0) null);
        this.b = obj;
    }

    public f(androidx.camera.core.imagecapture.n nVar, g1 g1Var) {
        this.f368a = 12;
        this.f371e = nVar;
        this.f369c = (com.android.volley.toolbox.d) nVar.f1377g;
        this.f370d = (androidx.compose.foundation.lazy.staggeredgrid.j) nVar.f1378h;
        this.b = g1Var;
    }

    public f(long j2, long j3, long j4) {
        this.f368a = 3;
        this.b = androidx.compose.runtime.t.p(new androidx.compose.ui.geometry.e(j2));
        this.f369c = androidx.compose.runtime.t.p(new androidx.compose.ui.geometry.b(j3));
        this.f370d = androidx.compose.runtime.t.p(new androidx.compose.ui.geometry.b(j4));
        this.f371e = androidx.compose.runtime.t.p(new androidx.compose.ui.geometry.b(j3));
    }

    public f(m1 m1Var, boolean[] zArr) {
        this.f368a = 14;
        this.b = m1Var;
        this.f369c = zArr;
        int i2 = m1Var.f18639a;
        this.f370d = new boolean[i2];
        this.f371e = new boolean[i2];
    }
}
