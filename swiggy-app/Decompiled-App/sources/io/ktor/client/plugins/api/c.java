package io.ktor.client.plugins.api;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Drawable;
import android.media.MediaCodec;
import android.media.MediaFormat;
import android.media.RingtoneManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.view.Choreographer;
import android.view.Surface;
import android.widget.ImageView;
import androidx.appcompat.app.c0;
import androidx.appcompat.app.d0;
import androidx.camera.camera2.internal.d2;
import androidx.camera.camera2.internal.g0;
import androidx.camera.camera2.internal.l;
import androidx.camera.core.impl.CameraCaptureMetaData$AeState;
import androidx.camera.core.impl.CameraCaptureMetaData$AfState;
import androidx.camera.core.impl.CameraCaptureMetaData$AwbState;
import androidx.camera.core.v0;
import androidx.camera.core.x0;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.work.BackoffPolicy;
import androidx.work.ExistingWorkPolicy;
import androidx.work.NetworkType;
import androidx.work.e0;
import androidx.work.multiprocess.p;
import androidx.work.t;
import coil.request.CachePolicy;
import coil.request.NullRequestDataException;
import coil.request.n;
import coil.size.Scale;
import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.bumptech.glide.load.resource.bitmap.u;
import com.facebook.appevents.j;
import com.google.android.exoplayer2.audio.j0;
import com.google.android.exoplayer2.audio.l0;
import com.google.android.exoplayer2.mediacodec.k;
import com.google.android.gms.internal.maps.zzc;
import com.google.android.gms.internal.measurement.zzrw;
import com.google.android.gms.maps.MapView;
import com.google.android.gms.measurement.internal.f1;
import com.google.android.gms.measurement.internal.m0;
import com.google.android.gms.measurement.internal.n0;
import com.google.android.gms.measurement.internal.u3;
import com.google.android.gms.measurement.internal.w3;
import com.google.android.play.core.splitinstall.internal.zzbl;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.mixpanel.android.sessionreplay.models.i;
import com.moengage.core.internal.exception.SecurityModuleMissingException;
import com.moengage.core.internal.model.storage.SupportedEncryptionDataType;
import com.moengage.core.internal.security.SecurityHandler;
import com.newrelic.agent.android.instrumentation.BitmapFactoryInstrumentation;
import com.newrelic.agent.android.instrumentation.SQLiteInstrumentation;
import com.payu.threedsui.constants.UIConstant;
import com.swiggy.android.dw.schema.model.v2.k1;
import com.swiggy.android.dw.schema.model.v2.m1;
import defpackage.w;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commonsui.ui.arch.BaseFragment;
import in.swiggy.android.discovery.usecases.z0;
import in.swiggy.android.feature.deviceId.DeviceIdWorker;
import in.swiggy.android.feature.landing.navigation.v;
import in.swiggy.android.instamart_base.product.transformers.ImItemTransformer;
import in.swiggy.android.mvvm.home.e1;
import in.swiggy.android.notificationkit.models.PushNotificationType;
import in.swiggy.android.notificationkit.pushnotification.LiveUpdateTracker$ImageSlot;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import io.ktor.client.plugins.m;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import javax.crypto.SecretKey;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptySet;
import kotlin.collections.b0;
import kotlin.collections.f0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.a0;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.x;
import kotlin.reflect.KTypeProjection;
import kotlin.reflect.KVariance;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public class c implements m, androidx.camera.core.impl.utils.futures.c, u, k, com.google.android.exoplayer2.text.f, m0, com.moengage.core.internal.storage.preference.c, com.swiggy.android.dw.schema.mutator.a, in.swiggy.android.menucommons.intefaces.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f85982a;
    public Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f85983c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f85984d;

    public c(String str, Function0 function0, Function1 function1) {
        a0 a0VarD;
        this.f85982a = 0;
        function0.getClass();
        this.b = function0;
        this.f85983c = function1;
        kotlin.jvm.internal.f fVarA = q.a(d.class);
        try {
            kotlin.reflect.m mVar = KTypeProjection.f87500c;
            kotlin.jvm.internal.f fVarA2 = q.a(c.class);
            KVariance kVariance = KVariance.INVARIANT;
            q.f87457a.getClass();
            x xVar = new x(fVarA2, kVariance);
            List listSingletonList = Collections.singletonList(q.c(Object.class));
            listSingletonList.getClass();
            if (xVar.f87465e != null) {
                throw new IllegalStateException(("Upper bounds of type parameter '" + xVar + "' have already been initialized.").toString());
            }
            xVar.f87465e = listSingletonList;
            a0 a0VarB = r.b(xVar, Collections.EMPTY_LIST, false);
            mVar.getClass();
            a0VarD = q.d(d.class, kotlin.reflect.m.a(a0VarB));
            this.f85984d = new io.ktor.util.a(str, new io.ktor.util.reflect.a(fVarA, a0VarD));
        } catch (Throwable unused) {
            a0VarD = null;
        }
    }

    public static String F(int i2, String str) {
        Object failure;
        int iR;
        if (kotlin.text.x.x(str, "http", true)) {
            try {
                kotlin.k kVar = Result.b;
                failure = Uri.parse(str).getHost();
            } catch (Throwable th) {
                kotlin.k kVar2 = Result.b;
                failure = new Result.Failure(th);
            }
            if (failure instanceof Result.Failure) {
                failure = null;
            }
            String str2 = (String) failure;
            if (str2 == null) {
                str2 = "";
            }
            if (StringsKt.K(str2, "swiggy", true) && (iR = StringsKt.R(str, "/upload/", 0, false, 6)) >= 0 && !StringsKt.K(str, "w_", false) && !StringsKt.K(str, "h_", false)) {
                int i3 = iR + 8;
                return l.p(str.substring(0, i3), w.l("w_", ",h_", i2, i2, ",c_fit,f_webp,q_auto"), RemoteSettings.FORWARD_SLASH_STRING, str.substring(i3));
            }
        }
        return str;
    }

    public static coil.request.e K(coil.request.k kVar, Throwable th) {
        Drawable drawableB;
        if (th instanceof NullRequestDataException) {
            kVar.getClass();
            coil.request.b bVar = kVar.F;
            bVar.getClass();
            coil.request.b bVar2 = coil.util.e.f13419a;
            Integer num = kVar.D;
            bVar.getClass();
            drawableB = coil.util.e.b(kVar, num);
        } else {
            Integer num2 = kVar.D;
            kVar.F.getClass();
            drawableB = coil.util.e.b(kVar, num2);
        }
        return new coil.request.e(drawableB, kVar, th);
    }

    public static int M(List list) {
        Iterator it = list.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            int i3 = i2 + 1;
            if (((i) it.next()).f23678a == 2) {
                return i2;
            }
            i2 = i3;
        }
        return -1;
    }

    public static PushNotificationType R(int i2, String str, String str2, boolean z) {
        if (z) {
            return PushNotificationType.LIVE_UPDATE;
        }
        if ("edm".equalsIgnoreCase(str)) {
            return PushNotificationType.RATINGS;
        }
        if ("pay-on-delivery".equalsIgnoreCase(str)) {
            return PushNotificationType.AUTOPAY;
        }
        if (ImItemTransformer.CBCC_CASHBACK.equalsIgnoreCase(str)) {
            return PushNotificationType.CASHBACK;
        }
        if (i2 == 130) {
            return PushNotificationType.HELP;
        }
        return "ITEM_CONFIRMATION_TONE".equals(str2) ? PushNotificationType.TRACK : PushNotificationType.MISCELLANEOUS;
    }

    public static boolean T(coil.request.k kVar, Bitmap.Config config) {
        if (!d0.x(config)) {
            return true;
        }
        if (!kVar.n) {
            return false;
        }
        coil.target.b bVar = kVar.f13352c;
        if (!(bVar instanceof coil.target.a)) {
            return true;
        }
        ImageView imageView = ((coil.target.a) bVar).b;
        return !imageView.isAttachedToWindow() || imageView.isHardwareAccelerated();
    }

    @Override // io.ktor.client.plugins.m
    public Object A(Function1 function1) {
        Object objInvoke = ((Function0) this.b).invoke();
        function1.invoke(objInvoke);
        return new d((io.ktor.util.a) this.f85984d, objInvoke, (Function1) this.f85983c);
    }

    @Override // com.moengage.core.internal.storage.preference.c
    public Set B(EmptySet emptySet) {
        emptySet.getClass();
        try {
            Serializable serializableP = P("sent_activity_list");
            Set set = serializableP instanceof Set ? (Set) serializableP : null;
            return set == null ? emptySet : set;
        } catch (Throwable th) {
            Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
            com.moengage.firebase.a.q(1, th, null, new com.moengage.core.internal.storage.preference.a(this, 1), 4);
            return emptySet;
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.k
    public ByteBuffer C(int i2) {
        return com.google.android.exoplayer2.util.x.f19759a >= 21 ? ((MediaCodec) this.b).getOutputBuffer(i2) : ((ByteBuffer[]) this.f85984d)[i2];
    }

    @Override // com.moengage.core.internal.storage.preference.c
    public void D(float f2, String str) {
        try {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
            byteBufferAllocate.putInt(SupportedEncryptionDataType.FLOAT.getId());
            byteBufferAllocate.putFloat(f2);
            byte[] bArrArray = byteBufferAllocate.array();
            bArrArray.getClass();
            H(str, bArrArray);
        } catch (Throwable th) {
            Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
            com.moengage.firebase.a.q(1, th, null, new com.moengage.core.internal.storage.preference.a(this, 9), 4);
        }
    }

    @Override // com.bumptech.glide.load.resource.bitmap.u
    public ImageHeaderParser$ImageType E() {
        return kotlin.jvm.internal.m.D((List) this.f85983c, com.bumptech.glide.util.b.c((ByteBuffer) this.b));
    }

    public Object G() {
        Object objRemoveLast;
        synchronized (this.f85983c) {
            objRemoveLast = ((ArrayDeque) this.b).removeLast();
        }
        return objRemoveLast;
    }

    public void H(String str, byte[] bArr) throws SecurityModuleMissingException {
        SharedPreferences.Editor editorPutString;
        Lazy lazy = com.moengage.core.internal.security.a.f24563a;
        SecretKey secretKey = (SecretKey) ((Lazy) this.f85984d).getF87262a();
        secretKey.getClass();
        bArr.getClass();
        SecurityHandler securityHandlerC = com.moengage.core.internal.security.a.c();
        if (securityHandlerC == null) {
            throw new SecurityModuleMissingException();
        }
        String strEncryptUsingSecretKey = securityHandlerC.encryptUsingSecretKey(secretKey, bArr);
        SharedPreferences.Editor editorEdit = ((SharedPreferences) this.f85983c).edit();
        if (editorEdit == null || (editorPutString = editorEdit.putString(str, strEncryptUsingSecretKey)) == null) {
            return;
        }
        editorPutString.apply();
    }

    public void I(x0 x0Var) throws Exception {
        Object objG;
        v0 v0VarT0 = x0Var.T0();
        androidx.camera.core.impl.m mVar = v0VarT0 instanceof androidx.camera.core.internal.c ? ((androidx.camera.core.internal.c) v0VarT0).f1651a : null;
        if ((mVar.o() != CameraCaptureMetaData$AfState.LOCKED_FOCUSED && mVar.o() != CameraCaptureMetaData$AfState.PASSIVE_FOCUSED) || mVar.x() != CameraCaptureMetaData$AeState.CONVERGED || mVar.r() != CameraCaptureMetaData$AwbState.CONVERGED) {
            ((c0) this.f85984d).getClass();
            x0Var.close();
            return;
        }
        synchronized (this.f85983c) {
            try {
                objG = ((ArrayDeque) this.b).size() >= 3 ? G() : null;
                ((ArrayDeque) this.b).addFirst(x0Var);
            } catch (Throwable th) {
                throw th;
            }
        }
        if (((c0) this.f85984d) == null || objG == null) {
            return;
        }
        ((x0) objG).close();
    }

    public void J(i iVar) {
        ArrayList arrayList = (ArrayList) this.f85983c;
        ReentrantReadWriteLock reentrantReadWriteLock = (ReentrantReadWriteLock) this.f85984d;
        ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
        lock.getClass();
        lock.lock();
        try {
            int size = arrayList.size();
            lock.unlock();
            if (size >= 1000) {
                L(1);
            }
            ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
            writeLock.getClass();
            writeLock.lock();
            try {
                arrayList.add(iVar);
            } finally {
                writeLock.unlock();
            }
        } catch (Throwable th) {
            lock.unlock();
            throw th;
        }
    }

    public void L(int i2) {
        ArrayList arrayList = (ArrayList) this.f85983c;
        ReentrantReadWriteLock reentrantReadWriteLock = (ReentrantReadWriteLock) this.f85984d;
        ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
        lock.getClass();
        lock.lock();
        try {
            List listE0 = CollectionsKt.E0(arrayList);
            lock.unlock();
            int iMin = Math.min(i2, listE0.size());
            List listSubList = listE0.subList(0, iMin);
            int iM = M(listE0.subList(iMin, listE0.size()));
            if (M(listSubList) >= 0 && iM >= 0) {
                iMin += iM;
            }
            ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
            writeLock.getClass();
            writeLock.lock();
            for (int i3 = 0; i3 < iMin; i3++) {
                try {
                    f0.B(arrayList);
                } catch (Throwable th) {
                    writeLock.unlock();
                    throw th;
                }
            }
            writeLock.unlock();
        } catch (Throwable th2) {
            lock.unlock();
            throw th2;
        }
    }

    public ObservableBoolean N() {
        return (ObservableBoolean) this.f85983c;
    }

    public ObservableBoolean O() {
        return (ObservableBoolean) this.f85984d;
    }

    public Serializable P(String str) throws SecurityModuleMissingException {
        String string = ((SharedPreferences) this.f85983c).getString(str, null);
        if (string != null) {
            Lazy lazy = com.moengage.core.internal.security.a.f24563a;
            SecretKey secretKey = (SecretKey) ((Lazy) this.f85984d).getF87262a();
            secretKey.getClass();
            SecurityHandler securityHandlerC = com.moengage.core.internal.security.a.c();
            if (securityHandlerC == null) {
                throw new SecurityModuleMissingException();
            }
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(securityHandlerC.decryptUsingSecretKey(secretKey, string));
            byteBufferWrap.position(0);
            com.moengage.core.internal.model.storage.a aVar = SupportedEncryptionDataType.Companion;
            int i2 = byteBufferWrap.getInt();
            aVar.getClass();
            SupportedEncryptionDataType supportedEncryptionDataType = (SupportedEncryptionDataType) SupportedEncryptionDataType.map.get(Integer.valueOf(i2));
            switch (supportedEncryptionDataType == null ? -1 : com.moengage.core.internal.storage.preference.b.f24599a[supportedEncryptionDataType.ordinal()]) {
                case 1:
                    int i3 = byteBufferWrap.getInt();
                    ByteBuffer byteBufferSlice = byteBufferWrap.slice();
                    byteBufferWrap.limit(i3);
                    return StandardCharsets.UTF_8.decode(byteBufferSlice).toString();
                case 2:
                    LinkedHashSet linkedHashSet = new LinkedHashSet();
                    while (byteBufferWrap.hasRemaining()) {
                        int i4 = byteBufferWrap.getInt();
                        ByteBuffer byteBufferSlice2 = byteBufferWrap.slice();
                        byteBufferSlice2.limit(i4);
                        byteBufferWrap.position(byteBufferWrap.position() + i4);
                        String string2 = StandardCharsets.UTF_8.decode(byteBufferSlice2).toString();
                        string2.getClass();
                        linkedHashSet.add(string2);
                    }
                    return linkedHashSet;
                case 3:
                    return Integer.valueOf(byteBufferWrap.getInt());
                case 4:
                    return Float.valueOf(byteBufferWrap.getFloat());
                case 5:
                    return Long.valueOf(byteBufferWrap.getLong());
                case 6:
                    return Boolean.valueOf(byteBufferWrap.get() != 0);
            }
        }
        return null;
    }

    public void Q(com.google.android.gms.maps.i iVar) {
        try {
            com.google.android.gms.maps.internal.e eVar = (com.google.android.gms.maps.internal.e) this.f85983c;
            com.google.android.gms.maps.k kVar = new com.google.android.gms.maps.k(iVar);
            Parcel parcelZza = eVar.zza();
            zzc.zzg(parcelZza, kVar);
            eVar.zzc(9, parcelZza);
        } catch (RemoteException e2) {
            com.google.android.exoplayer2.extractor.mp3.d.i(e2);
        }
    }

    public ObservableField S() {
        return (ObservableField) this.b;
    }

    public void U(LiveData liveData) {
        liveData.getClass();
        liveData.observe((BaseFragment) this.b, new in.swiggy.android.commons.utils.m(new v(this, 1)));
    }

    public void V(MediatorLiveData mediatorLiveData) {
        mediatorLiveData.getClass();
        mediatorLiveData.observe((BaseFragment) this.b, new in.swiggy.android.commons.utils.m(new v(this, 0)));
    }

    public void W(MutableLiveData mutableLiveData) {
        mutableLiveData.getClass();
        mutableLiveData.observe((BaseFragment) this.b, new in.swiggy.android.commons.utils.m(new v(this, 2)));
    }

    public void X(LiveData liveData) {
        liveData.getClass();
        liveData.observe((LifecycleOwner) this.f85984d, new in.swiggy.android.commons.utils.m(new in.swiggy.android.menupage.service.a(this, 4)));
    }

    public HashMap Y(boolean z, Intent intent, String str, int i2) {
        if (z) {
            String stringExtra = intent.getStringExtra("channel_id");
            if (stringExtra == null) {
                stringExtra = "";
            }
            Bundle extras = intent.getExtras();
            in.swiggy.android.notificationkit.models.c cVarH = in.swiggy.android.widgetlist.menufooter.di.a.H(extras != null ? extras.getString("metaInfo") : null);
            HashMap map = new HashMap(3);
            b0(map, "start", cVarH.f60388h, new in.swiggy.android.notificationkit.utils.c(str == null ? "" : str, stringExtra, i2, LiveUpdateTracker$ImageSlot.START_ICON));
            b0(map, "end", cVarH.f60389i, new in.swiggy.android.notificationkit.utils.c(str == null ? "" : str, stringExtra, i2, LiveUpdateTracker$ImageSlot.END_ICON));
            String str2 = cVarH.f60390j;
            if (str == null) {
                str = "";
            }
            b0(map, "tracker", str2, new in.swiggy.android.notificationkit.utils.c(str, stringExtra, i2, LiveUpdateTracker$ImageSlot.TRACKER_ICON));
            if (!map.isEmpty()) {
                return map;
            }
        }
        return null;
    }

    public void Z() {
        ((ObservableField) this.b).b();
        ((ObservableBoolean) this.f85984d).b();
    }

    @Override // com.google.android.exoplayer2.mediacodec.k
    public MediaFormat a() {
        return ((MediaCodec) this.b).getOutputFormat();
    }

    public n a0(coil.request.k kVar, coil.size.f fVar) {
        Bitmap.Config config = ((kVar.f13358i.isEmpty() || kotlin.collections.x.u(coil.util.h.f13422a, kVar.f13356g)) && T(kVar, kVar.f13356g) && ((in.swiggy.android.foodcartcommons.services.c) this.f85984d).d(fVar)) ? kVar.f13356g : Bitmap.Config.ARGB_8888;
        CachePolicy cachePolicy = ((coil.util.m) this.f85983c).f13431d ? kVar.s : CachePolicy.DISABLED;
        boolean z = kVar.o && kVar.f13358i.isEmpty() && config != Bitmap.Config.ALPHA_8;
        in.swiggy.android.discovery.viewmodels.l lVar = fVar.f13400a;
        coil.size.b bVar = coil.size.b.f13398c;
        return new n(kVar.f13351a, config, fVar, (lVar.equals(bVar) || fVar.b.equals(bVar)) ? Scale.FIT : kVar.z, coil.util.e.a(kVar), z, kVar.p, kVar.f13355f, kVar.f13360k, kVar.f13361l, kVar.A, kVar.q, kVar.r, cachePolicy);
    }

    @Override // com.moengage.core.internal.storage.preference.c
    public void b(int i2, String str) {
        try {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
            byteBufferAllocate.putInt(SupportedEncryptionDataType.INT.getId());
            byteBufferAllocate.putInt(i2);
            byte[] bArrArray = byteBufferAllocate.array();
            bArrArray.getClass();
            H(str, bArrArray);
        } catch (Throwable th) {
            Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
            com.moengage.firebase.a.q(1, th, null, new com.moengage.core.internal.storage.preference.a(this, 5), 4);
        }
    }

    public void b0(HashMap map, String str, String str2, in.swiggy.android.notificationkit.utils.c cVar) {
        Bitmap bitmapQ;
        if (str2 != null) {
            if (!kotlin.text.x.x(str2, "http", true)) {
                str2 = null;
            }
            if (str2 == null || (bitmapQ = in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.q((Context) this.f85983c, F(64, str2), 64, 64, cVar)) == null) {
                return;
            }
            map.put(str, bitmapQ);
        }
    }

    @Override // io.ktor.client.plugins.m
    public void c(Object obj, io.ktor.client.a aVar) {
        d dVar = (d) obj;
        dVar.getClass();
        aVar.getClass();
        b bVar = new b(dVar.f85985a, aVar, dVar.b);
        dVar.f85986c.invoke(bVar);
        dVar.f85987d = bVar.f85981d;
        for (e eVar : bVar.f85980c) {
            eVar.getClass();
            eVar.f85988a.a(aVar, eVar.b);
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x007e  */
    /* JADX WARN: Code duplicated, block: B:39:0x0093  */
    /* JADX WARN: Code duplicated, block: B:47:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:54:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:57:0x00ee A[Catch: all -> 0x018e, TryCatch #0 {all -> 0x018e, blocks: (B:3:0x0019, B:5:0x0025, B:14:0x0037, B:16:0x0040, B:18:0x004d, B:21:0x0055, B:23:0x005f, B:24:0x0063, B:29:0x0072, B:32:0x007f, B:34:0x0087, B:40:0x0096, B:42:0x009e, B:48:0x00ad, B:50:0x00e0, B:57:0x00ee, B:61:0x00f6, B:64:0x0100, B:69:0x010d, B:82:0x0132, B:76:0x011d, B:78:0x0123, B:80:0x0129, B:87:0x0144, B:94:0x016f, B:90:0x0163, B:93:0x016b, B:26:0x006a), top: B:99:0x0019 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:60:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:63:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:65:0x0106  */
    /* JADX WARN: Code duplicated, block: B:69:0x010d A[Catch: all -> 0x018e, TryCatch #0 {all -> 0x018e, blocks: (B:3:0x0019, B:5:0x0025, B:14:0x0037, B:16:0x0040, B:18:0x004d, B:21:0x0055, B:23:0x005f, B:24:0x0063, B:29:0x0072, B:32:0x007f, B:34:0x0087, B:40:0x0096, B:42:0x009e, B:48:0x00ad, B:50:0x00e0, B:57:0x00ee, B:61:0x00f6, B:64:0x0100, B:69:0x010d, B:82:0x0132, B:76:0x011d, B:78:0x0123, B:80:0x0129, B:87:0x0144, B:94:0x016f, B:90:0x0163, B:93:0x016b, B:26:0x006a), top: B:99:0x0019 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x0113  */
    /* JADX WARN: Code duplicated, block: B:72:0x0116  */
    /* JADX WARN: Code duplicated, block: B:74:0x0119 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:75:0x011b  */
    /* JADX WARN: Code duplicated, block: B:76:0x011d A[Catch: all -> 0x018e, TryCatch #0 {all -> 0x018e, blocks: (B:3:0x0019, B:5:0x0025, B:14:0x0037, B:16:0x0040, B:18:0x004d, B:21:0x0055, B:23:0x005f, B:24:0x0063, B:29:0x0072, B:32:0x007f, B:34:0x0087, B:40:0x0096, B:42:0x009e, B:48:0x00ad, B:50:0x00e0, B:57:0x00ee, B:61:0x00f6, B:64:0x0100, B:69:0x010d, B:82:0x0132, B:76:0x011d, B:78:0x0123, B:80:0x0129, B:87:0x0144, B:94:0x016f, B:90:0x0163, B:93:0x016b, B:26:0x006a), top: B:99:0x0019 }] */
    /* JADX WARN: Code duplicated, block: B:78:0x0123 A[Catch: all -> 0x018e, TryCatch #0 {all -> 0x018e, blocks: (B:3:0x0019, B:5:0x0025, B:14:0x0037, B:16:0x0040, B:18:0x004d, B:21:0x0055, B:23:0x005f, B:24:0x0063, B:29:0x0072, B:32:0x007f, B:34:0x0087, B:40:0x0096, B:42:0x009e, B:48:0x00ad, B:50:0x00e0, B:57:0x00ee, B:61:0x00f6, B:64:0x0100, B:69:0x010d, B:82:0x0132, B:76:0x011d, B:78:0x0123, B:80:0x0129, B:87:0x0144, B:94:0x016f, B:90:0x0163, B:93:0x016b, B:26:0x006a), top: B:99:0x0019 }] */
    /* JADX WARN: Code duplicated, block: B:79:0x0128  */
    /* JADX WARN: Code duplicated, block: B:82:0x0132 A[Catch: all -> 0x018e, TryCatch #0 {all -> 0x018e, blocks: (B:3:0x0019, B:5:0x0025, B:14:0x0037, B:16:0x0040, B:18:0x004d, B:21:0x0055, B:23:0x005f, B:24:0x0063, B:29:0x0072, B:32:0x007f, B:34:0x0087, B:40:0x0096, B:42:0x009e, B:48:0x00ad, B:50:0x00e0, B:57:0x00ee, B:61:0x00f6, B:64:0x0100, B:69:0x010d, B:82:0x0132, B:76:0x011d, B:78:0x0123, B:80:0x0129, B:87:0x0144, B:94:0x016f, B:90:0x0163, B:93:0x016b, B:26:0x006a), top: B:99:0x0019 }] */
    /* JADX WARN: Code duplicated, block: B:86:0x0143  */
    /* JADX WARN: Code duplicated, block: B:89:0x0161  */
    /* JADX WARN: Code duplicated, block: B:90:0x0163 A[Catch: all -> 0x018e, TryCatch #0 {all -> 0x018e, blocks: (B:3:0x0019, B:5:0x0025, B:14:0x0037, B:16:0x0040, B:18:0x004d, B:21:0x0055, B:23:0x005f, B:24:0x0063, B:29:0x0072, B:32:0x007f, B:34:0x0087, B:40:0x0096, B:42:0x009e, B:48:0x00ad, B:50:0x00e0, B:57:0x00ee, B:61:0x00f6, B:64:0x0100, B:69:0x010d, B:82:0x0132, B:76:0x011d, B:78:0x0123, B:80:0x0129, B:87:0x0144, B:94:0x016f, B:90:0x0163, B:93:0x016b, B:26:0x006a), top: B:99:0x0019 }] */
    /* JADX WARN: Code duplicated, block: B:92:0x0169  */
    /* JADX WARN: Code duplicated, block: B:93:0x016b A[Catch: all -> 0x018e, TryCatch #0 {all -> 0x018e, blocks: (B:3:0x0019, B:5:0x0025, B:14:0x0037, B:16:0x0040, B:18:0x004d, B:21:0x0055, B:23:0x005f, B:24:0x0063, B:29:0x0072, B:32:0x007f, B:34:0x0087, B:40:0x0096, B:42:0x009e, B:48:0x00ad, B:50:0x00e0, B:57:0x00ee, B:61:0x00f6, B:64:0x0100, B:69:0x010d, B:82:0x0132, B:76:0x011d, B:78:0x0123, B:80:0x0129, B:87:0x0144, B:94:0x016f, B:90:0x0163, B:93:0x016b, B:26:0x006a), top: B:99:0x0019 }] */
    public void c0(String str, String str2, Intent intent, String str3, String str4, int i2, String str5) {
        String str6;
        Uri defaultUri;
        boolean z;
        boolean z2;
        String stringExtra;
        boolean z3;
        boolean z4;
        Bitmap bitmapQ;
        in.swiggy.android.notificationkit.utils.c cVar;
        boolean z5;
        String value;
        boolean zO;
        boolean zO2;
        Bundle extras;
        String string;
        String str7;
        String str8;
        String stringExtra2;
        IFeatureFlags iFeatureFlags = (IFeatureFlags) this.f85984d;
        Context context = (Context) this.f85983c;
        try {
            boolean zEqualsIgnoreCase = "live-notification".equalsIgnoreCase(intent.getStringExtra("type"));
            if ((zEqualsIgnoreCase || !TextUtils.isEmpty(str2)) && str != null) {
                String str9 = str2 == null ? "" : str2;
                in.swiggy.android.notificationkit.utils.l lVar = (in.swiggy.android.notificationkit.utils.l) this.b;
                lVar.getClass();
                if (str5 != null) {
                    Map map = in.swiggy.android.notificationkit.utils.l.b;
                    Integer num = (Integer) map.get(str5);
                    str6 = "";
                    if ((num != null ? num.intValue() : -1) != -1) {
                        in.swiggy.android.mvvm.services.k kVar = lVar.f60458a;
                        Integer num2 = (Integer) map.get(str5);
                        defaultUri = kVar.r(num2 != null ? num2.intValue() : -1);
                    }
                    z = zEqualsIgnoreCase || in.swiggy.android.accounts.utils.b.x(iFeatureFlags.getValue("live_update_hero_image_device_policy"));
                    String stringExtra3 = intent.getStringExtra("type");
                    if (str3 != null || StringsKt.T(str3)) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    boolean z6 = !z2;
                    stringExtra = intent.getStringExtra("metaInfo");
                    if (stringExtra != null || StringsKt.T(stringExtra)) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    Uri uri = defaultUri;
                    StringBuilder sb = new StringBuilder("Live hero render: type=");
                    sb.append(stringExtra3);
                    sb.append(", isLiveUpdate=");
                    sb.append(zEqualsIgnoreCase);
                    sb.append(", heroImageEnabled=");
                    sb.append(z);
                    sb.append(", imageUrlPresent=");
                    sb.append(z6);
                    sb.append(", metaInfoPresent=");
                    sb.append(!z3);
                    in.swiggy.android.commons.utils.w.e("NotificationUtils", sb.toString());
                    if (zEqualsIgnoreCase || Build.VERSION.SDK_INT >= 36) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    bitmapQ = null;
                    if (zEqualsIgnoreCase) {
                        if (str4 == null) {
                            str8 = str6;
                        } else {
                            str8 = str4;
                        }
                        stringExtra2 = intent.getStringExtra("channel_id");
                        if (stringExtra2 == null) {
                            stringExtra2 = str6;
                        }
                        cVar = new in.swiggy.android.notificationkit.utils.c(str8, stringExtra2, i2, LiveUpdateTracker$ImageSlot.HERO);
                    } else {
                        cVar = null;
                    }
                    if (z && z4) {
                        if (str3 == null) {
                            if (StringsKt.T(str3)) {
                                str7 = null;
                            } else {
                                str7 = str3;
                            }
                            if (str7 == null) {
                                if (zEqualsIgnoreCase) {
                                    extras = intent.getExtras();
                                    if (extras != null) {
                                        string = extras.getString("metaInfo");
                                    } else {
                                        string = null;
                                    }
                                    str7 = in.swiggy.android.widgetlist.menufooter.di.a.H(string).f60384d;
                                } else {
                                    str7 = null;
                                }
                            }
                        } else if (zEqualsIgnoreCase) {
                            str7 = null;
                        } else {
                            extras = intent.getExtras();
                            if (extras != null) {
                                string = extras.getString("metaInfo");
                            } else {
                                string = null;
                            }
                            str7 = in.swiggy.android.widgetlist.menufooter.di.a.H(string).f60384d;
                        }
                        if (str7 != null) {
                            bitmapQ = in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.q(context, F(256, str7), 256, 256, cVar);
                        }
                    }
                    if (zEqualsIgnoreCase || !z4) {
                        z5 = false;
                    } else {
                        z5 = true;
                    }
                    HashMap mapY = Y(z5, intent, str4, i2);
                    int color = context.getColor(in.swiggy.android.notificationkit.b.notification_color);
                    iFeatureFlags.getClass();
                    value = iFeatureFlags.getValue("use_remote_work");
                    zO = j.O("true", true);
                    if (value == null) {
                        zO2 = zO;
                    } else if (StringsKt.T(value)) {
                        zO2 = false;
                    } else {
                        zO2 = j.O(value, zO);
                    }
                    intent.putExtra("flag_key_user_remote_worker", zO2);
                    in.swiggy.android.notificationkit.utils.n.a(R(i2, str4, str5, zEqualsIgnoreCase), context).f(context, new in.swiggy.android.notificationkit.models.d(i2, intent, str, str9, bitmapQ, uri, color, str5, mapY, z));
                }
                str6 = "";
                defaultUri = RingtoneManager.getDefaultUri(2);
                if (zEqualsIgnoreCase) {
                }
                String stringExtra4 = intent.getStringExtra("type");
                if (str3 != null) {
                    z2 = true;
                } else {
                    z2 = true;
                }
                boolean z7 = !z2;
                stringExtra = intent.getStringExtra("metaInfo");
                if (stringExtra != null) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                Uri uri2 = defaultUri;
                StringBuilder sb2 = new StringBuilder("Live hero render: type=");
                sb2.append(stringExtra4);
                sb2.append(", isLiveUpdate=");
                sb2.append(zEqualsIgnoreCase);
                sb2.append(", heroImageEnabled=");
                sb2.append(z);
                sb2.append(", imageUrlPresent=");
                sb2.append(z7);
                sb2.append(", metaInfoPresent=");
                sb2.append(!z3);
                in.swiggy.android.commons.utils.w.e("NotificationUtils", sb2.toString());
                if (zEqualsIgnoreCase) {
                    z4 = true;
                } else {
                    z4 = true;
                }
                bitmapQ = null;
                if (zEqualsIgnoreCase) {
                    if (str4 == null) {
                        str8 = str6;
                    } else {
                        str8 = str4;
                    }
                    stringExtra2 = intent.getStringExtra("channel_id");
                    if (stringExtra2 == null) {
                        stringExtra2 = str6;
                    }
                    cVar = new in.swiggy.android.notificationkit.utils.c(str8, stringExtra2, i2, LiveUpdateTracker$ImageSlot.HERO);
                } else {
                    cVar = null;
                }
                if (z) {
                    if (str3 == null) {
                        if (StringsKt.T(str3)) {
                            str7 = str3;
                        } else {
                            str7 = null;
                        }
                        if (str7 == null) {
                            if (zEqualsIgnoreCase) {
                                str7 = null;
                            } else {
                                extras = intent.getExtras();
                                if (extras != null) {
                                    string = extras.getString("metaInfo");
                                } else {
                                    string = null;
                                }
                                str7 = in.swiggy.android.widgetlist.menufooter.di.a.H(string).f60384d;
                            }
                        }
                    } else if (zEqualsIgnoreCase) {
                        str7 = null;
                    } else {
                        extras = intent.getExtras();
                        if (extras != null) {
                            string = extras.getString("metaInfo");
                        } else {
                            string = null;
                        }
                        str7 = in.swiggy.android.widgetlist.menufooter.di.a.H(string).f60384d;
                    }
                    if (str7 != null) {
                        bitmapQ = in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.q(context, F(256, str7), 256, 256, cVar);
                    }
                }
                if (zEqualsIgnoreCase) {
                    z5 = false;
                } else {
                    z5 = false;
                }
                HashMap mapY2 = Y(z5, intent, str4, i2);
                int color2 = context.getColor(in.swiggy.android.notificationkit.b.notification_color);
                iFeatureFlags.getClass();
                value = iFeatureFlags.getValue("use_remote_work");
                zO = j.O("true", true);
                if (value == null) {
                    zO2 = zO;
                } else if (StringsKt.T(value)) {
                    zO2 = false;
                } else {
                    zO2 = j.O(value, zO);
                }
                intent.putExtra("flag_key_user_remote_worker", zO2);
                in.swiggy.android.notificationkit.utils.n.a(R(i2, str4, str5, zEqualsIgnoreCase), context).f(context, new in.swiggy.android.notificationkit.models.d(i2, intent, str, str9, bitmapQ, uri2, color2, str5, mapY2, z));
            }
        } catch (Throwable th) {
            FirebaseCrashlytics.getInstance().recordException(th);
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.k
    public void d(int i2) {
        ((MediaCodec) this.b).setVideoScalingMode(i2);
    }

    public void d0() {
        IFeatureFlags iFeatureFlags = (IFeatureFlags) this.f85983c;
        boolean z = false;
        if (j.O(iFeatureFlags.getValue("consumer_android_fingerprint_enabled"), false) && j.O(iFeatureFlags.getValue("consumer_android_fingerprint_wp_enabled"), false)) {
            z = true;
        }
        if (j.C(Boolean.valueOf(z))) {
            return;
        }
        int iS = j.S(Integer.parseInt("10"), iFeatureFlags.getValue("consumer_android_fingerprint_start_delay"));
        NetworkType networkType = NetworkType.NOT_REQUIRED;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        NetworkType networkType2 = NetworkType.CONNECTED;
        androidx.work.e eVar = new androidx.work.e(com.airbnb.lottie.compose.a.e(networkType2, null), networkType2, false, false, false, false, -1L, -1L, CollectionsKt.I0(linkedHashSet));
        t tVar = (t) new t(DeviceIdWorker.class).f(iS, TimeUnit.SECONDS);
        tVar.f12388c.f12662j = eVar;
        androidx.work.u uVar = (androidx.work.u) ((t) tVar.e(BackoffPolicy.EXPONENTIAL, 1L, TimeUnit.MINUTES)).b();
        Object f87262a = ((Lazy) this.f85984d).getF87262a();
        ExistingWorkPolicy existingWorkPolicy = ExistingWorkPolicy.REPLACE;
        f87262a.getClass();
        existingWorkPolicy.getClass();
        if (f87262a instanceof p) {
            ((p) f87262a).b("DeviceIdService", existingWorkPolicy, uVar);
        } else if (f87262a instanceof e0) {
            ((e0) f87262a).c("DeviceIdService", existingWorkPolicy, uVar);
        }
    }

    @Override // com.moengage.core.internal.storage.preference.c
    public void e(String str) {
        SharedPreferences.Editor editorRemove;
        SharedPreferences.Editor editorEdit = ((SharedPreferences) this.f85983c).edit();
        if (editorEdit == null || (editorRemove = editorEdit.remove(str)) == null) {
            return;
        }
        editorRemove.apply();
    }

    public Object e0() {
        Object obj = this.b;
        Field field = (Field) this.f85983c;
        Class cls = (Class) this.f85984d;
        try {
            return cls.cast(field.get(obj));
        } catch (Exception e2) {
            String name = field.getName();
            String name2 = obj.getClass().getName();
            String name3 = cls.getName();
            StringBuilder sbW = w.w("Failed to get value of field ", name, " of type ", name2, " on object of type ");
            sbW.append(name3);
            throw new zzbl(sbW.toString(), e2);
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.k
    public ByteBuffer f(int i2) {
        return com.google.android.exoplayer2.util.x.f19759a >= 21 ? ((MediaCodec) this.b).getInputBuffer(i2) : ((ByteBuffer[]) this.f85983c)[i2];
    }

    public void f0(Object obj) {
        Object obj2 = this.b;
        Field field = (Field) this.f85983c;
        try {
            field.set(obj2, obj);
        } catch (Exception e2) {
            String name = field.getName();
            String name2 = obj2.getClass().getName();
            String name3 = ((Class) this.f85984d).getName();
            StringBuilder sbW = w.w("Failed to set value of field ", name, " of type ", name2, " on object of type ");
            sbW.append(name3);
            throw new zzbl(sbW.toString(), e2);
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.k
    public void flush() {
        ((MediaCodec) this.b).flush();
    }

    @Override // com.google.android.exoplayer2.text.f
    public int g(long j2) {
        long[] jArr = (long[]) this.f85984d;
        int iB = com.google.android.exoplayer2.util.x.b(jArr, j2, false);
        if (iB < jArr.length) {
            return iB;
        }
        return -1;
    }

    @Override // com.moengage.core.internal.storage.preference.c
    public boolean getBoolean(String str, boolean z) {
        try {
            Serializable serializableP = P(str);
            Boolean bool = serializableP instanceof Boolean ? (Boolean) serializableP : null;
            if (bool != null) {
                return bool.booleanValue();
            }
            return false;
        } catch (Throwable th) {
            Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
            com.moengage.firebase.a.q(1, th, null, new com.moengage.core.internal.storage.preference.a(this, 8), 4);
            return false;
        }
    }

    @Override // com.moengage.core.internal.storage.preference.c
    public int getInt(String str, int i2) {
        try {
            Serializable serializableP = P(str);
            Integer num = serializableP instanceof Integer ? (Integer) serializableP : null;
            return num != null ? num.intValue() : i2;
        } catch (Throwable th) {
            Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
            com.moengage.firebase.a.q(1, th, null, new com.moengage.core.internal.storage.preference.a(this, 7), 4);
            return i2;
        }
    }

    @Override // io.ktor.client.plugins.m
    public io.ktor.util.a getKey() {
        return (io.ktor.util.a) this.f85984d;
    }

    @Override // com.moengage.core.internal.storage.preference.c
    public long getLong(String str) {
        try {
            Serializable serializableP = P(str);
            Long l2 = serializableP instanceof Long ? (Long) serializableP : null;
            if (l2 != null) {
                return l2.longValue();
            }
            return 0L;
        } catch (Throwable th) {
            Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
            com.moengage.firebase.a.q(1, th, null, new com.moengage.core.internal.storage.preference.a(this, 4), 4);
            return 0L;
        }
    }

    @Override // com.moengage.core.internal.storage.preference.c
    public String getString(String str, String str2) {
        try {
            Serializable serializableP = P(str);
            String str3 = serializableP instanceof String ? (String) serializableP : null;
            return str3 == null ? str2 : str3;
        } catch (Throwable th) {
            Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
            com.moengage.firebase.a.q(1, th, null, new com.moengage.core.internal.storage.preference.a(this, 3), 4);
            return str2;
        }
    }

    @Override // com.bumptech.glide.load.resource.bitmap.u
    public Bitmap h(BitmapFactory.Options options) {
        return BitmapFactoryInstrumentation.decodeStream(new coil.decode.j(com.bumptech.glide.util.b.c((ByteBuffer) this.b)), null, options);
    }

    @Override // com.google.android.exoplayer2.mediacodec.k
    public void j(Surface surface) {
        ((MediaCodec) this.b).setOutputSurface(surface);
    }

    @Override // com.google.android.exoplayer2.text.f
    public List k(long j2) {
        List list = (List) this.b;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i2 = 0; i2 < list.size(); i2++) {
            long[] jArr = (long[]) this.f85983c;
            int i3 = i2 * 2;
            if (jArr[i3] <= j2 && j2 < jArr[i3 + 1]) {
                com.google.android.exoplayer2.text.webvtt.c cVar = (com.google.android.exoplayer2.text.webvtt.c) list.get(i2);
                com.google.android.exoplayer2.text.b bVar = cVar.f19209a;
                if (bVar.f18995e == -3.4028235E38f) {
                    arrayList2.add(cVar);
                } else {
                    arrayList.add(bVar);
                }
            }
        }
        Collections.sort(arrayList2, new d2(11));
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            com.google.android.exoplayer2.text.a aVarA = ((com.google.android.exoplayer2.text.webvtt.c) arrayList2.get(i4)).f19209a.a();
            aVarA.f18983e = (-1) - i4;
            aVarA.f18984f = 1;
            arrayList.add(aVarA.a());
        }
        return arrayList;
    }

    @Override // com.google.android.exoplayer2.mediacodec.k
    public void l(com.google.android.exoplayer2.video.g gVar, Handler handler) {
        ((MediaCodec) this.b).setOnFrameRenderedListener(new com.google.android.exoplayer2.mediacodec.a(this, gVar, 1), handler);
    }

    @Override // com.bumptech.glide.load.resource.bitmap.u
    public int m() {
        List list = (List) this.f85983c;
        ByteBuffer byteBufferC = com.bumptech.glide.util.b.c((ByteBuffer) this.b);
        com.bumptech.glide.load.engine.bitmap_recycle.h hVar = (com.bumptech.glide.load.engine.bitmap_recycle.h) this.f85984d;
        if (byteBufferC != null) {
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                try {
                    int iC = ((com.bumptech.glide.load.c) list.get(i2)).c(byteBufferC, hVar);
                    if (iC != -1) {
                        return iC;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return -1;
    }

    @Override // com.google.android.exoplayer2.mediacodec.k
    public void n(Bundle bundle) {
        ((MediaCodec) this.b).setParameters(bundle);
    }

    @Override // com.google.android.exoplayer2.text.f
    public long o(int i2) {
        long[] jArr = (long[]) this.f85984d;
        com.google.android.exoplayer2.util.c.e(i2 >= 0);
        com.google.android.exoplayer2.util.c.e(i2 < jArr.length);
        return jArr[i2];
    }

    @Override // androidx.camera.core.impl.utils.futures.c
    public void onFailure(Throwable th) {
        ((androidx.camera.view.c) this.f85984d).f1980f = null;
        ArrayList arrayList = (ArrayList) this.b;
        if (arrayList.isEmpty()) {
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((androidx.camera.core.impl.u) this.f85983c).f((androidx.camera.core.impl.j) it.next());
        }
        arrayList.clear();
    }

    @Override // androidx.camera.core.impl.utils.futures.c
    public void onSuccess(Object obj) {
        ((androidx.camera.view.c) this.f85984d).f1980f = null;
    }

    @Override // com.moengage.core.internal.storage.preference.c
    public void p(long j2, String str) {
        try {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(12);
            byteBufferAllocate.putInt(SupportedEncryptionDataType.LONG.getId());
            byteBufferAllocate.putLong(j2);
            byte[] bArrArray = byteBufferAllocate.array();
            bArrArray.getClass();
            H(str, bArrArray);
        } catch (Throwable th) {
            Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
            com.moengage.firebase.a.q(1, th, null, new com.moengage.core.internal.storage.preference.a(this, 6), 4);
        }
    }

    @Override // com.moengage.core.internal.storage.preference.c
    public void putBoolean(String str, boolean z) {
        try {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(5);
            byteBufferAllocate.putInt(SupportedEncryptionDataType.BOOLEAN.getId());
            byteBufferAllocate.put(z ? (byte) 1 : (byte) 0);
            byte[] bArrArray = byteBufferAllocate.array();
            bArrArray.getClass();
            H(str, bArrArray);
        } catch (Throwable th) {
            Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
            com.moengage.firebase.a.q(1, th, null, new com.moengage.core.internal.storage.preference.a(this, 10), 4);
        }
    }

    @Override // com.moengage.core.internal.storage.preference.c
    public void putString(String str, String str2) {
        str2.getClass();
        try {
            Charset charset = StandardCharsets.UTF_8;
            charset.getClass();
            byte[] bytes = str2.getBytes(charset);
            bytes.getClass();
            int length = bytes.length;
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(length + 8);
            byteBufferAllocate.putInt(SupportedEncryptionDataType.STRING.getId());
            byteBufferAllocate.putInt(length);
            byteBufferAllocate.put(bytes);
            byte[] bArrArray = byteBufferAllocate.array();
            bArrArray.getClass();
            H(str, bArrArray);
        } catch (Throwable unused) {
            Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
            com.moengage.firebase.a.q(0, null, null, new com.moengage.core.internal.storage.preference.a(this, 2), 7);
        }
    }

    @Override // com.moengage.core.internal.storage.preference.c
    public void putStringSet(String str, Set set) {
        try {
            ArrayList<byte[]> arrayList = new ArrayList(set.size());
            int size = set.size() * 4;
            Iterator it = set.iterator();
            while (it.hasNext()) {
                String str2 = (String) it.next();
                Charset charset = StandardCharsets.UTF_8;
                charset.getClass();
                byte[] bytes = str2.getBytes(charset);
                bytes.getClass();
                arrayList.add(bytes);
                size += bytes.length;
            }
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(size + 4);
            byteBufferAllocate.putInt(SupportedEncryptionDataType.STRING_SET.getId());
            for (byte[] bArr : arrayList) {
                byteBufferAllocate.putInt(bArr.length);
                byteBufferAllocate.put(bArr);
            }
            byte[] bArrArray = byteBufferAllocate.array();
            bArrArray.getClass();
            H(str, bArrArray);
        } catch (Throwable th) {
            Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
            com.moengage.firebase.a.q(1, th, null, new com.moengage.core.internal.storage.preference.a(this, 0), 4);
        }
    }

    @Override // in.swiggy.android.menucommons.intefaces.d
    public void q(int i2, String str) {
        str.getClass();
        ((Function1) this.f85983c).invoke(in.swiggy.android.menucommons.generator.b.a(new in.swiggy.android.menucommons.generator.a((RestaurantEntity) this.b, (Map) this.f85984d), "swiggy://menu?restaurant_id=" + str + "&subSource=store-selector"));
    }

    @Override // com.google.android.exoplayer2.mediacodec.k
    public void r(int i2, long j2) {
        ((MediaCodec) this.b).releaseOutputBuffer(i2, j2);
    }

    @Override // com.google.android.exoplayer2.mediacodec.k
    public void release() {
        this.f85983c = null;
        this.f85984d = null;
        ((MediaCodec) this.b).release();
    }

    @Override // com.google.android.exoplayer2.mediacodec.k
    public int s() {
        return ((MediaCodec) this.b).dequeueInputBuffer(0L);
    }

    @Override // com.google.android.exoplayer2.mediacodec.k
    public int t(MediaCodec.BufferInfo bufferInfo) {
        int iDequeueOutputBuffer;
        MediaCodec mediaCodec = (MediaCodec) this.b;
        do {
            iDequeueOutputBuffer = mediaCodec.dequeueOutputBuffer(bufferInfo, 0L);
            if (iDequeueOutputBuffer == -3 && com.google.android.exoplayer2.util.x.f19759a < 21) {
                this.f85984d = mediaCodec.getOutputBuffers();
            }
        } while (iDequeueOutputBuffer == -3);
        return iDequeueOutputBuffer;
    }

    public String toString() {
        switch (this.f85982a) {
            case 16:
                return "CollapsedTemplate(type='" + ((String) this.b) + "', layoutStyle=" + ((com.moengage.richnotification.internal.models.i) this.f85983c) + ", cards=" + ((ArrayList) this.f85984d) + ')';
            default:
                return super.toString();
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.k
    public void u(int i2, int i3, int i4, long j2) {
        ((MediaCodec) this.b).queueInputBuffer(i2, 0, i3, j2, i4);
    }

    @Override // com.swiggy.android.dw.schema.mutator.a
    public m1 v() {
        com.swiggy.android.dw.schema.model.v2.i iVar = (com.swiggy.android.dw.schema.model.v2.i) this.b;
        Function1 function1 = (Function1) this.f85983c;
        com.swiggy.android.dw.schema.model.v2.i iVar2 = (com.swiggy.android.dw.schema.model.v2.i) this.f85984d;
        if (iVar2 == null) {
            List<com.swiggy.android.dw.schema.model.v2.c> list = iVar.f26045e;
            ArrayList arrayList = new ArrayList(b0.q(list, 10));
            for (com.swiggy.android.dw.schema.model.v2.c cVar : list) {
                arrayList.add(new com.swiggy.android.dw.schema.model.v2.c((m1) function1.invoke(cVar.b), cVar.f26010c));
            }
            return com.swiggy.android.dw.schema.model.v2.i.d(iVar, null, null, arrayList, 3);
        }
        k1 k1VarU = in.swiggy.android.widget.multisizemxn.item.n.u(iVar.f26044d, iVar2.f26044d, new com.swiggy.android.dw.schema.model.v2.i(iVar2.f26043c, (k1) null, 6).f26044d);
        List<com.swiggy.android.dw.schema.model.v2.c> list2 = iVar.f26045e;
        ArrayList arrayList2 = new ArrayList(b0.q(list2, 10));
        for (com.swiggy.android.dw.schema.model.v2.c cVar2 : list2) {
            arrayList2.add(new com.swiggy.android.dw.schema.model.v2.c((m1) function1.invoke(cVar2.b), cVar2.f26010c));
        }
        return com.swiggy.android.dw.schema.model.v2.i.d(iVar, null, k1VarU, arrayList2, 1);
    }

    @Override // com.google.android.exoplayer2.text.f
    public int w() {
        return ((long[]) this.f85984d).length;
    }

    @Override // com.google.android.exoplayer2.mediacodec.k
    public void x(int i2, boolean z) {
        ((MediaCodec) this.b).releaseOutputBuffer(i2, z);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00ab A[Catch: all -> 0x0048, TryCatch #0 {all -> 0x0048, blocks: (B:34:0x00bb, B:7:0x0023, B:9:0x0039, B:24:0x0076, B:26:0x0091, B:28:0x009c, B:30:0x00a7, B:31:0x00ab, B:14:0x004b, B:17:0x005d, B:23:0x006b, B:20:0x0064, B:32:0x00af, B:33:0x00ba), top: B:39:0x001b, inners: #1 }] */
    @Override // com.google.android.gms.measurement.internal.m0
    public void y(String str, int i2, Throwable th, byte[] bArr, Map map) {
        u3 u3Var = (u3) this.f85984d;
        String str2 = (String) this.b;
        long j2 = ((w3) this.f85983c).f21702a;
        u3Var.zzl().v();
        u3Var.Y();
        try {
            if ((i2 == 200 || i2 == 204) && th == null) {
                com.google.android.gms.measurement.internal.i iVar = u3Var.f21660c;
                u3.p(iVar);
                Long lValueOf = Long.valueOf(j2);
                iVar.v();
                iVar.z();
                if (!zzrw.zza() || ((f1) iVar.b).f21416g.I(null, com.google.android.gms.measurement.internal.t.y0)) {
                    SQLiteDatabase sQLiteDatabaseD = iVar.D();
                    String[] strArr = {String.valueOf(lValueOf)};
                    try {
                        if ((sQLiteDatabaseD == null ? sQLiteDatabaseD.delete("upload_queue", "rowid=?", strArr) : SQLiteInstrumentation.delete(sQLiteDatabaseD, "upload_queue", "rowid=?", strArr)) != 1) {
                            iVar.zzj().f21446j.b("Deleted fewer rows from upload_queue than expected");
                        }
                    } catch (SQLiteException e2) {
                        iVar.zzj().f21443g.c("Failed to delete a MeasurementBatch in a upload_queue table", e2);
                        throw e2;
                    }
                }
                u3Var.zzj().o.a(str2, "Successfully uploaded batch from upload queue. appId, status", Integer.valueOf(i2));
                if (u3Var.M().I(null, com.google.android.gms.measurement.internal.t.y0)) {
                    n0 n0Var = u3Var.b;
                    u3.p(n0Var);
                    if (n0Var.D()) {
                        com.google.android.gms.measurement.internal.i iVar2 = u3Var.f21660c;
                        u3.p(iVar2);
                        if (iVar2.E0(str2)) {
                            u3Var.O(str2);
                        } else {
                            u3Var.A();
                        }
                    } else {
                        u3Var.A();
                    }
                } else {
                    u3Var.A();
                }
            } else {
                u3Var.zzj().o.a(str2, "Network upload failed. Will retry later. appId, status", Integer.valueOf(i2));
                com.google.android.gms.measurement.internal.i iVar3 = u3Var.f21660c;
                u3.p(iVar3);
                iVar3.T(Long.valueOf(j2));
                u3Var.A();
            }
            u3Var.u = false;
            u3Var.y();
        } catch (Throwable th2) {
            u3Var.u = false;
            u3Var.y();
            throw th2;
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.k
    public void z(int i2, com.google.android.exoplayer2.decoder.b bVar, long j2) {
        ((MediaCodec) this.b).queueSecureInputBuffer(i2, 0, bVar.f17142i, j2, 0);
    }

    @Override // com.bumptech.glide.load.resource.bitmap.u
    public void i() {
    }

    public /* synthetic */ c(Object obj, Serializable serializable, Object obj2, int i2) {
        this.f85982a = i2;
        this.f85984d = obj;
        this.b = serializable;
        this.f85983c = obj2;
    }

    public c(MapView mapView, com.google.android.gms.maps.internal.e eVar) {
        this.f85982a = 11;
        this.f85983c = eVar;
        com.google.android.gms.common.internal.c0.i(mapView);
        this.b = mapView;
    }

    public c(com.swiggy.android.dw.schema.model.v2.i iVar, com.swiggy.android.dw.schema.model.v2.i iVar2, Function1 function1) {
        this.f85982a = 17;
        iVar.getClass();
        this.b = iVar;
        this.f85984d = iVar2;
        this.f85983c = function1;
    }

    public c(ObservableArrayList observableArrayList) {
        this.f85982a = 22;
        observableArrayList.getClass();
        this.b = observableArrayList;
        this.f85983c = new com.mixpanel.android.util.b(observableArrayList);
        this.f85984d = new z0(this);
    }

    public c(in.swiggy.android.menucommons.intefaces.d dVar, in.swiggy.android.menupage.subpages.fasteroutletnudge.service.a aVar, LifecycleOwner lifecycleOwner) {
        this.f85982a = 27;
        aVar.getClass();
        lifecycleOwner.getClass();
        this.b = dVar;
        this.f85983c = aVar;
        this.f85984d = lifecycleOwner;
    }

    public c(BaseFragment baseFragment, in.swiggy.android.feature.landing.service.g gVar, in.swiggy.android.discovery.services.a aVar) {
        this.f85982a = 25;
        gVar.getClass();
        aVar.getClass();
        this.b = baseFragment;
        this.f85983c = gVar;
        this.f85984d = aVar;
    }

    public c(in.swiggy.android.smart_filters.g gVar, String str) {
        this.f85982a = 19;
        str.getClass();
        this.b = gVar;
        this.f85983c = str;
        this.f85984d = new LinkedHashMap();
    }

    public c(String str, com.moengage.richnotification.internal.models.i iVar, ArrayList arrayList) {
        this.f85982a = 16;
        str.getClass();
        this.b = str;
        this.f85983c = iVar;
        this.f85984d = arrayList;
    }

    public c(coil.g gVar, coil.util.m mVar) {
        Object jVar;
        this.f85982a = 6;
        this.b = gVar;
        this.f85983c = mVar;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 < 26) {
            boolean z = coil.util.a.f13416a;
        } else {
            if (!coil.util.a.f13416a) {
                if (i2 != 26 && i2 != 27) {
                    jVar = new coil.util.j(true);
                } else {
                    jVar = new coil.util.k(5);
                }
            }
            this.f85984d = jVar;
        }
        jVar = new coil.util.j(false);
        this.f85984d = jVar;
    }

    public c(Context context, SharedPreferences sharedPreferences, IFeatureFlags iFeatureFlags) {
        this.f85982a = 24;
        context.getClass();
        iFeatureFlags.getClass();
        this.b = context;
        this.f85983c = iFeatureFlags;
        this.f85984d = LazyKt.lazy(new in.swiggy.android.dodigitalmenu.ui.bottomsheet.b(this, 18));
    }

    public c(ArrayList arrayList) {
        this.f85982a = 10;
        this.b = Collections.unmodifiableList(new ArrayList(arrayList));
        this.f85983c = new long[arrayList.size() * 2];
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            com.google.android.exoplayer2.text.webvtt.c cVar = (com.google.android.exoplayer2.text.webvtt.c) arrayList.get(i2);
            int i3 = i2 * 2;
            long[] jArr = (long[]) this.f85983c;
            jArr[i3] = cVar.b;
            jArr[i3 + 1] = cVar.f19210c;
        }
        long[] jArr2 = (long[]) this.f85983c;
        long[] jArrCopyOf = Arrays.copyOf(jArr2, jArr2.length);
        this.f85984d = jArrCopyOf;
        Arrays.sort(jArrCopyOf);
    }

    public c(in.swiggy.android.notificationkit.utils.l lVar, Context context, IFeatureFlags iFeatureFlags) {
        this.f85982a = 28;
        lVar.getClass();
        context.getClass();
        iFeatureFlags.getClass();
        this.b = lVar;
        this.f85983c = context;
        this.f85984d = iFeatureFlags;
    }

    public c(RestaurantEntity restaurantEntity, Map map, Function1 function1) {
        this.f85982a = 18;
        this.b = restaurantEntity;
        this.f85984d = map;
        this.f85983c = function1;
    }

    public c(SharedPreferences sharedPreferences, String str) {
        this.f85982a = 15;
        sharedPreferences.getClass();
        this.b = str;
        this.f85983c = sharedPreferences;
        this.f85984d = LazyKt.lazy(new com.google.accompanist.drawablepainter.a(this, 15));
    }

    public c(c0 c0Var) {
        this.f85982a = 2;
        this.f85983c = new Object();
        this.b = new ArrayDeque(3);
        this.f85984d = c0Var;
    }

    public c(in.swiggy.android.commonsui.utils.dls.i iVar, BucketKey$BucketKeyValue bucketKey$BucketKeyValue) {
        this.f85982a = 20;
        this.f85983c = iVar;
        this.f85984d = bucketKey$BucketKeyValue;
        this.b = new in.swiggy.android.commonapp.navigator.d(2);
    }

    public /* synthetic */ c(int i2, Object obj, Object obj2, Object obj3) {
        this.f85982a = i2;
        this.b = obj;
        this.f85983c = obj2;
        this.f85984d = obj3;
    }

    public c(MediaCodec mediaCodec) {
        this.f85982a = 9;
        this.b = mediaCodec;
        if (com.google.android.exoplayer2.util.x.f19759a < 21) {
            this.f85983c = mediaCodec.getInputBuffers();
            this.f85984d = mediaCodec.getOutputBuffers();
        }
    }

    public c(com.google.android.exoplayer2.audio.k[] kVarArr) {
        this.f85982a = 8;
        j0 j0Var = new j0();
        l0 l0Var = new l0();
        l0Var.f17014c = 1.0f;
        l0Var.f17015d = 1.0f;
        com.google.android.exoplayer2.audio.j jVar = com.google.android.exoplayer2.audio.j.f16988e;
        l0Var.f17016e = jVar;
        l0Var.f17017f = jVar;
        l0Var.f17018g = jVar;
        l0Var.f17019h = jVar;
        ByteBuffer byteBuffer = com.google.android.exoplayer2.audio.k.f16997a;
        l0Var.f17022k = byteBuffer;
        l0Var.f17023l = byteBuffer.asShortBuffer();
        l0Var.f17024m = byteBuffer;
        l0Var.b = -1;
        com.google.android.exoplayer2.audio.k[] kVarArr2 = new com.google.android.exoplayer2.audio.k[kVarArr.length + 2];
        this.b = kVarArr2;
        System.arraycopy(kVarArr, 0, kVarArr2, 0, kVarArr.length);
        this.f85983c = j0Var;
        this.f85984d = l0Var;
        kVarArr2[kVarArr.length] = j0Var;
        kVarArr2[kVarArr.length + 1] = l0Var;
    }

    public c(e1 e1Var) {
        this.f85982a = 5;
        this.b = e1Var;
        this.f85983c = Choreographer.getInstance();
        this.f85984d = new androidx.dynamicanimation.animation.a(this);
    }

    public c(int i2) {
        this.f85982a = i2;
        switch (i2) {
            case 14:
                this.f85983c = new ArrayList();
                this.f85984d = new ReentrantReadWriteLock();
                break;
            case 23:
                this.b = new HashMap();
                break;
            case 26:
                break;
            case 29:
                this.b = new AtomicInteger();
                this.f85983c = new AtomicInteger();
                this.f85984d = new AtomicInteger();
                break;
            default:
                this.b = new androidx.collection.w(8);
                break;
        }
    }

    public c(androidx.camera.camera2.internal.e eVar) {
        this.f85982a = 1;
        this.f85984d = eVar;
        this.f85983c = new AtomicBoolean(false);
        this.b = ((g0) eVar.b).f1078d.schedule(new androidx.camera.camera2.internal.c0(this, 1), UIConstant.DOUBLE_CLICK_TIME_INTERVAL, TimeUnit.MILLISECONDS);
    }
}
