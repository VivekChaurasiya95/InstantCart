package com.google.android.exoplayer2.extractor.mp3;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.text.Layout;
import com.google.android.exoplayer2.o0;
import com.google.android.exoplayer2.source.b1;
import com.google.android.exoplayer2.source.l1;
import com.google.android.exoplayer2.source.m1;
import com.google.android.exoplayer2.trackselection.t;
import com.google.android.exoplayer2.trackselection.u;
import com.google.android.gms.internal.ads.zzgzg;
import com.google.android.gms.internal.ads.zzgzh;
import com.google.android.gms.internal.mlkit_genai_prompt.zzaou;
import com.google.android.gms.maps.model.RuntimeRemoteException;
import com.google.android.gms.tasks.Task;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.n0;
import com.google.firebase.messaging.FcmBroadcastProcessor;
import com.google.firebase.messaging.reporting.MessagingClientEventExtension;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.firebase.remoteconfig.internal.ConfigFetchHandler;
import com.google.gson.JsonIOException;
import com.newrelic.agent.android.sessionReplay.SessionReplayReporter;
import com.newrelic.agent.android.sessionReplay.recovery.SessionReplayOrphanRecoverer;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class d implements com.google.android.exoplayer2.f, com.google.android.gms.tasks.c, com.google.android.datatransport.e, com.google.android.gms.tasks.h, SessionReplayOrphanRecoverer.ReplayUploader, com.google.android.gms.tasks.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17355a;

    public /* synthetic */ d(int i2) {
        this.f17355a = i2;
    }

    public static /* synthetic */ void c() throws zzgzg {
        throw new zzgzg("Protocol message tag had invalid wire type.");
    }

    public static /* synthetic */ void d(int i2, int i3) {
        throw new IllegalArgumentException("Length too large: " + i2 + i3);
    }

    public static /* synthetic */ void e(Object obj, int i2, Object obj2, Object obj3, int i3) {
        StringBuilder sb = new StringBuilder();
        sb.append(obj);
        sb.append(obj2);
        sb.append(i2);
        sb.append(obj3);
        sb.append(i3);
        throw new IllegalArgumentException(sb.toString());
    }

    public static /* synthetic */ void f(Object obj, String str) {
        throw new JsonIOException(str + ((Object) obj.toString()));
    }

    public static /* synthetic */ void g(String str) throws zzgzh {
        throw new zzgzh(str);
    }

    public static /* synthetic */ void h(String str, Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        throw new IllegalArgumentException(str + obj + obj2 + obj3 + obj4 + obj5);
    }

    public static /* synthetic */ void i(Throwable th) {
        throw new RuntimeRemoteException(th);
    }

    public static /* synthetic */ void j(Object obj, String str) throws ParseException {
        throw new ParseException(str + obj, 0);
    }

    public static /* synthetic */ void k(String str) throws zzaou {
        throw new zzaou(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.exoplayer2.f
    public com.google.android.exoplayer2.g a(Bundle bundle) {
        com.google.android.exoplayer2.source.ads.a[] aVarArr;
        float f2;
        int i2;
        float f3;
        int i3;
        int i4;
        boolean z = true;
        int i5 = 0;
        switch (this.f17355a) {
            case 3:
                coil.request.f fVar = o0.H;
                ArrayList parcelableArrayList = bundle.getParcelableArrayList(Integer.toString(0, 36));
                ImmutableList immutableListM = ImmutableList.m();
                if (parcelableArrayList != null) {
                    immutableListM = com.google.android.exoplayer2.util.b.f(fVar, parcelableArrayList);
                }
                return new l1(bundle.getString(Integer.toString(1, 36), ""), (o0[]) immutableListM.toArray(new o0[0]));
            case 4:
                ArrayList parcelableArrayList2 = bundle.getParcelableArrayList(Integer.toString(0, 36));
                ImmutableList immutableListM2 = ImmutableList.m();
                if (parcelableArrayList2 != null) {
                    immutableListM2 = com.google.android.exoplayer2.util.b.f(l1.f18628e, parcelableArrayList2);
                }
                return new m1((l1[]) immutableListM2.toArray(new l1[0]));
            case 5:
                ArrayList parcelableArrayList3 = bundle.getParcelableArrayList(Integer.toString(1, 36));
                if (parcelableArrayList3 == null) {
                    aVarArr = new com.google.android.exoplayer2.source.ads.a[0];
                } else {
                    com.google.android.exoplayer2.source.ads.a[] aVarArr2 = new com.google.android.exoplayer2.source.ads.a[parcelableArrayList3.size()];
                    while (i5 < parcelableArrayList3.size()) {
                        aVarArr2[i5] = (com.google.android.exoplayer2.source.ads.a) com.google.android.exoplayer2.source.ads.a.f18158h.a((Bundle) parcelableArrayList3.get(i5));
                        i5++;
                    }
                    aVarArr = aVarArr2;
                }
                return new com.google.android.exoplayer2.source.ads.b(aVarArr, bundle.getLong(Integer.toString(2, 36), 0L), bundle.getLong(Integer.toString(3, 36), -9223372036854775807L), bundle.getInt(Integer.toString(4, 36)));
            case 6:
                long j2 = bundle.getLong(Integer.toString(0, 36));
                int i6 = bundle.getInt(Integer.toString(1, 36), -1);
                ArrayList parcelableArrayList4 = bundle.getParcelableArrayList(Integer.toString(2, 36));
                int[] intArray = bundle.getIntArray(Integer.toString(3, 36));
                long[] longArray = bundle.getLongArray(Integer.toString(4, 36));
                long j3 = bundle.getLong(Integer.toString(5, 36));
                boolean z2 = bundle.getBoolean(Integer.toString(6, 36));
                if (intArray == null) {
                    intArray = new int[0];
                }
                int[] iArr = intArray;
                Uri[] uriArr = parcelableArrayList4 == null ? new Uri[0] : (Uri[]) parcelableArrayList4.toArray(new Uri[0]);
                if (longArray == null) {
                    longArray = new long[0];
                }
                return new com.google.android.exoplayer2.source.ads.a(j2, i6, iArr, uriArr, longArray, j3, z2);
            case 7:
            case 8:
            default:
                return new com.google.android.exoplayer2.video.b(bundle.getInt(Integer.toString(0, 36), -1), bundle.getByteArray(Integer.toString(3, 36)), bundle.getInt(Integer.toString(1, 36), -1), bundle.getInt(Integer.toString(2, 36), -1));
            case 9:
                CharSequence charSequence = bundle.getCharSequence(Integer.toString(0, 36));
                CharSequence charSequence2 = charSequence != null ? charSequence : null;
                Layout.Alignment alignment = (Layout.Alignment) bundle.getSerializable(Integer.toString(1, 36));
                Layout.Alignment alignment2 = alignment != null ? alignment : null;
                Layout.Alignment alignment3 = (Layout.Alignment) bundle.getSerializable(Integer.toString(2, 36));
                Layout.Alignment alignment4 = alignment3 != null ? alignment3 : null;
                Bitmap bitmap = (Bitmap) bundle.getParcelable(Integer.toString(3, 36));
                Bitmap bitmap2 = bitmap != null ? bitmap : null;
                if (bundle.containsKey(Integer.toString(4, 36)) && bundle.containsKey(Integer.toString(5, 36))) {
                    f2 = bundle.getFloat(Integer.toString(4, 36));
                    i2 = bundle.getInt(Integer.toString(5, 36));
                } else {
                    f2 = -3.4028235E38f;
                    i2 = Integer.MIN_VALUE;
                }
                int i7 = bundle.containsKey(Integer.toString(6, 36)) ? bundle.getInt(Integer.toString(6, 36)) : Integer.MIN_VALUE;
                float f4 = bundle.containsKey(Integer.toString(7, 36)) ? bundle.getFloat(Integer.toString(7, 36)) : -3.4028235E38f;
                int i8 = bundle.containsKey(Integer.toString(8, 36)) ? bundle.getInt(Integer.toString(8, 36)) : Integer.MIN_VALUE;
                if (bundle.containsKey(Integer.toString(10, 36)) && bundle.containsKey(Integer.toString(9, 36))) {
                    f3 = bundle.getFloat(Integer.toString(10, 36));
                    i3 = bundle.getInt(Integer.toString(9, 36));
                } else {
                    f3 = -3.4028235E38f;
                    i3 = Integer.MIN_VALUE;
                }
                float f5 = bundle.containsKey(Integer.toString(11, 36)) ? bundle.getFloat(Integer.toString(11, 36)) : -3.4028235E38f;
                float f6 = bundle.containsKey(Integer.toString(12, 36)) ? bundle.getFloat(Integer.toString(12, 36)) : -3.4028235E38f;
                if (bundle.containsKey(Integer.toString(13, 36))) {
                    i4 = bundle.getInt(Integer.toString(13, 36));
                } else {
                    i4 = -16777216;
                    z = false;
                }
                return new com.google.android.exoplayer2.text.b(charSequence2, alignment2, alignment4, bitmap2, f2, i2, i7, f4, i8, i3, f3, f5, f6, !bundle.getBoolean(Integer.toString(14, 36), false) ? false : z, i4, bundle.containsKey(Integer.toString(15, 36)) ? bundle.getInt(Integer.toString(15, 36)) : Integer.MIN_VALUE, bundle.containsKey(Integer.toString(16, 36)) ? bundle.getFloat(Integer.toString(16, 36)) : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            case 10:
                ArrayList parcelableArrayList5 = bundle.getParcelableArrayList(Integer.toString(0, 36));
                ImmutableList immutableListM3 = ImmutableList.m();
                if (parcelableArrayList5 != null) {
                    immutableListM3 = com.google.android.exoplayer2.util.b.f(t.f19287c, parcelableArrayList5);
                }
                n0 n0Var = new n0(4);
                while (i5 < immutableListM3.size()) {
                    t tVar = (t) immutableListM3.get(i5);
                    n0Var.b(tVar.f19288a, tVar);
                    i5++;
                }
                return new u(n0Var.a());
            case 11:
                Bundle bundle2 = bundle.getBundle(Integer.toString(0, 36));
                bundle2.getClass();
                coil.request.f fVar2 = o0.H;
                ArrayList parcelableArrayList6 = bundle2.getParcelableArrayList(Integer.toString(0, 36));
                ImmutableList immutableListM4 = ImmutableList.m();
                if (parcelableArrayList6 != null) {
                    immutableListM4 = com.google.android.exoplayer2.util.b.f(fVar2, parcelableArrayList6);
                }
                l1 l1Var = new l1(bundle2.getString(Integer.toString(1, 36), ""), (o0[]) immutableListM4.toArray(new o0[0]));
                int[] intArray2 = bundle.getIntArray(Integer.toString(1, 36));
                return intArray2 == null ? new t(l1Var) : new t(l1Var, com.google.common.primitives.a.a(intArray2));
        }
    }

    @Override // com.google.android.datatransport.e, io.reactivex.functions.c
    public Object apply(Object obj) {
        return ((MessagingClientEventExtension) obj).toByteArray();
    }

    public void b(Object obj) {
        ((b1) obj).b.getClass();
    }

    @Override // com.google.android.gms.tasks.e
    public void onFailure(Exception exc) {
        boolean z = com.payu.otpparser.b.f25146a;
        com.payu.otpparser.b.a(Intrinsics.i(exc.getMessage(), "Consent SmsRetriever failure"));
    }

    @Override // com.google.android.gms.tasks.h
    public Task then(Object obj) {
        return FirebaseRemoteConfig.lambda$fetch$4((ConfigFetchHandler.FetchResponse) obj);
    }

    @Override // com.newrelic.agent.android.sessionReplay.recovery.SessionReplayOrphanRecoverer.ReplayUploader
    public boolean upload(byte[] bArr, Map map) {
        return SessionReplayReporter.reportSessionReplayData(bArr, (Map<String, Object>) map);
    }

    @Override // com.google.android.gms.tasks.c
    public Object then(Task task) {
        return FcmBroadcastProcessor.lambda$startMessagingService$1(task);
    }
}
