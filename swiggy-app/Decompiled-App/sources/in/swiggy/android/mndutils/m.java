package in.swiggy.android.mndutils;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.params.InputConfiguration;
import android.hardware.camera2.params.OutputConfiguration;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.view.View;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.d0;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.camera.camera2.internal.compat.CameraAccessExceptionCompat;
import androidx.camera.camera2.internal.compat.o;
import androidx.camera.camera2.internal.compat.params.s;
import androidx.camera.camera2.internal.compat.params.t;
import androidx.camera.core.ProcessingException;
import androidx.compose.runtime.composer.gapbuffer.changelist.l0;
import androidx.compose.runtime.h1;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.motion.widget.x;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import coil3.request.CachePolicy;
import coil3.size.Precision;
import coil3.size.Scale;
import com.google.android.gms.common.internal.c0;
import com.google.android.gms.tasks.Task;
import com.google.android.play.core.integrity.y;
import com.swiggy.android.dw.schema.model.v2.h0;
import com.swiggy.android.dw.schema.model.v2.m1;
import in.juspay.airborne.ota.Constants;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.dagger.j1;
import in.swiggy.android.dagger.w1;
import in.swiggy.android.dagger.x2;
import in.swiggy.android.menupage.subpages.couponcard.fragment.MenuV4CouponCardBottomSheetFragment;
import in.swiggy.android.repositories.cart.services.CartServiceProviderExtensionsKt;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.feature.address.model.Address;
import in.swiggy.android.track.v4.service.e0;
import in.swiggy.dls.componentkit.addressSelector.BaseAddressSelectorItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$BooleanRef;
import org.bouncycastle.math.ec.a0;
import org.bouncycastle.math.ec.q;
import org.bouncycastle.math.ec.v;

/* JADX INFO: loaded from: classes6.dex */
public class m implements androidx.camera.core.impl.utils.futures.c, l0, com.google.android.exoplayer2.extractor.e, com.google.android.gms.tasks.h, com.swiggy.android.dw.schema.mutator.a, in.swiggy.android.commonsui.ui.fragment.c, in.swiggy.android.dls.imageloading.b, in.swiggy.android.commonsui.ui.fragment.f, x, v, org.mobilenativefoundation.store.cache5.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f57183a;
    public Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f57184c;

    public m(EditText editText) {
        this.f57183a = 4;
        this.b = editText;
        androidx.emoji2.viewsintegration.i iVar = new androidx.emoji2.viewsintegration.i(editText);
        this.f57184c = iVar;
        editText.addTextChangedListener(iVar);
        if (androidx.emoji2.viewsintegration.a.b == null) {
            synchronized (androidx.emoji2.viewsintegration.a.f10609a) {
                try {
                    if (androidx.emoji2.viewsintegration.a.b == null) {
                        androidx.emoji2.viewsintegration.a aVar = new androidx.emoji2.viewsintegration.a();
                        try {
                            androidx.emoji2.viewsintegration.a.f10610c = Class.forName("android.text.DynamicLayout$ChangeWatcher", false, androidx.emoji2.viewsintegration.a.class.getClassLoader());
                        } catch (Throwable unused) {
                        }
                        androidx.emoji2.viewsintegration.a.b = aVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        editText.setEditableFactory(androidx.emoji2.viewsintegration.a.b);
    }

    @Override // androidx.constraintlayout.motion.widget.x
    public void a(MotionLayout motionLayout, int i2, int i3, float f2) {
        ((kotlin.jvm.functions.c) this.b).invoke(Integer.valueOf(i2), Integer.valueOf(i3), Float.valueOf(f2));
    }

    @Override // org.mobilenativefoundation.store.cache5.l
    public void add(Object obj) {
        org.mobilenativefoundation.store.cache5.d dVar = new org.mobilenativefoundation.store.cache5.d((org.mobilenativefoundation.store.cache5.m) obj);
        kotlinx.atomicfu.c cVar = (kotlinx.atomicfu.c) this.f57184c;
        while (true) {
            org.mobilenativefoundation.store.cache5.d dVar2 = (org.mobilenativefoundation.store.cache5.d) cVar.f87604a;
            org.mobilenativefoundation.store.cache5.d dVar3 = (org.mobilenativefoundation.store.cache5.d) dVar2.b.f87604a;
            if (dVar3 != null) {
                ((kotlinx.atomicfu.c) this.f57184c).a(dVar2, dVar3);
            } else if (dVar2.b.a(null, dVar)) {
                ((kotlinx.atomicfu.c) this.f57184c).a(dVar2, dVar);
                return;
            }
        }
    }

    @Override // in.swiggy.android.commonsui.ui.fragment.c, in.swiggy.android.commonsui.ui.fragment.f
    public void c() {
        switch (this.f57183a) {
            case 15:
                ((in.swiggy.android.mvvm.viewmodels.account.h) this.b).a((Address) this.f57184c);
                break;
            default:
                Intent intent = new Intent();
                intent.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
                intent.setData(Uri.fromParts(Constants.PACKAGE_DIR_NAME, ((AppCompatActivity) ((FragmentActivity) this.b)).getPackageName(), null));
                try {
                    ((e0) this.f57184c).f67164a.requireActivity().startActivityForResult(intent, 100);
                } catch (Throwable th) {
                    w.l("e0", th);
                }
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00e4  */
    @Override // com.google.android.exoplayer2.extractor.e
    public com.google.android.exoplayer2.extractor.d d(com.google.android.exoplayer2.extractor.k kVar, long j2) {
        int iA;
        long position = kVar.getPosition();
        int iMin = (int) Math.min(20000L, kVar.getLength() - position);
        com.bumptech.glide.util.a aVar = (com.bumptech.glide.util.a) this.f57184c;
        aVar.x(iMin);
        kVar.n(0, aVar.f15602a, iMin);
        int i2 = -1;
        int i3 = -1;
        long j3 = -9223372036854775807L;
        while (aVar.a() >= 4) {
            if (com.google.android.exoplayer2.extractor.flac.b.a(aVar.b, aVar.f15602a) != 442) {
                aVar.B(1);
            } else {
                aVar.B(4);
                long jC = com.google.android.exoplayer2.extractor.ts.w.c(aVar);
                if (jC != -9223372036854775807L) {
                    long jB = ((com.google.android.exoplayer2.util.w) this.b).b(jC);
                    if (jB > j2) {
                        return j3 == -9223372036854775807L ? new com.google.android.exoplayer2.extractor.d(-1, jB, position) : new com.google.android.exoplayer2.extractor.d(0, -9223372036854775807L, position + ((long) i3));
                    }
                    j3 = jB;
                    long j4 = 100000 + j3;
                    i3 = aVar.b;
                    if (j4 > j2) {
                        return new com.google.android.exoplayer2.extractor.d(0, -9223372036854775807L, position + ((long) i3));
                    }
                }
                int i4 = aVar.f15603c;
                if (aVar.a() >= 10) {
                    aVar.B(9);
                    int iQ = aVar.q() & 7;
                    if (aVar.a() >= iQ) {
                        aVar.B(iQ);
                        if (aVar.a() >= 4) {
                            if (com.google.android.exoplayer2.extractor.flac.b.a(aVar.b, aVar.f15602a) != 443) {
                                while (aVar.a() >= 4) {
                                    iA = com.google.android.exoplayer2.extractor.flac.b.a(aVar.b, aVar.f15602a);
                                    if (iA == 442) {
                                        break;
                                    }
                                    break;
                                }
                            }
                            aVar.B(4);
                            int iV = aVar.v();
                            if (aVar.a() < iV) {
                                aVar.A(i4);
                            } else {
                                aVar.B(iV);
                                while (aVar.a() >= 4) {
                                    iA = com.google.android.exoplayer2.extractor.flac.b.a(aVar.b, aVar.f15602a);
                                    if (iA == 442 || iA == 441 || (iA >>> 8) != 1) {
                                        break;
                                    }
                                    aVar.B(4);
                                    if (aVar.a() < 2) {
                                        aVar.A(i4);
                                        break;
                                    }
                                    aVar.A(Math.min(aVar.f15603c, aVar.b + aVar.v()));
                                }
                            }
                        } else {
                            aVar.A(i4);
                        }
                    } else {
                        aVar.A(i4);
                    }
                } else {
                    aVar.A(i4);
                }
                i2 = aVar.b;
            }
        }
        return j3 != -9223372036854775807L ? new com.google.android.exoplayer2.extractor.d(-2, j3, position + ((long) i2)) : com.google.android.exoplayer2.extractor.d.f17239d;
    }

    @Override // in.swiggy.android.commonsui.ui.fragment.c, in.swiggy.android.commonsui.ui.fragment.f
    public void e() {
        switch (this.f57183a) {
            case 15:
                in.swiggy.android.mvvm.viewmodels.account.h hVar = (in.swiggy.android.mvvm.viewmodels.account.h) this.b;
                Address address = (Address) this.f57184c;
                address.getClass();
                in.swiggy.android.mvvm.viewmodels.account.i iVar = hVar.f58011a;
                String id = address.getId();
                if (id == null) {
                    id = "";
                }
                iVar.r4();
                iVar.u4("no-delete-address-click", id, address.z());
                break;
        }
    }

    @Override // androidx.compose.runtime.composer.gapbuffer.changelist.l0
    public List f(Integer num) {
        List listF = ((l0) this.b).f(null);
        androidx.compose.runtime.composer.gapbuffer.k kVar = (androidx.compose.runtime.composer.gapbuffer.k) this.f57184c;
        int i2 = kVar.v;
        if (i2 < 0) {
            return listF;
        }
        return CollectionsKt.j0(listF, coil3.svg.internal.a.l(kVar, num, i2, Integer.valueOf(kVar.G(i2, kVar.b))));
    }

    @Override // androidx.compose.runtime.composer.gapbuffer.changelist.l0
    public boolean g() {
        return ((l0) this.b).g();
    }

    @Override // androidx.constraintlayout.motion.widget.x
    public void h(int i2, MotionLayout motionLayout) {
        ((Function1) this.f57184c).invoke(Integer.valueOf(i2));
    }

    @Override // org.bouncycastle.math.ec.v
    public org.bouncycastle.math.ec.w i(org.bouncycastle.math.ec.w wVar) {
        q[] qVarArr;
        q[] qVarArr2;
        a0 a0Var = wVar instanceof a0 ? (a0) wVar : null;
        a0 a0Var2 = (a0) this.b;
        int i2 = a0Var2.f89555f;
        int length = a0Var2.f89552c.length;
        if (a0Var != null && a0Var.f89555f >= i2 && (qVarArr = a0Var.f89552c) != null && qVarArr.length >= length && (qVarArr2 = a0Var.f89553d) != null && qVarArr2.length >= length) {
            int i3 = a0Var.f89551a;
            if (i3 > 0) {
                a0Var.f89551a = i3 - 1;
            }
            return a0Var;
        }
        a0 a0Var3 = new a0();
        a0Var3.f89551a = a0Var2.f89551a;
        q qVar = ((a0) this.b).f89554e;
        if (qVar != null) {
            a0Var3.f89554e = qVar.r((org.bouncycastle.math.ec.m) ((in.swiggy.android.mxn.feature.dineout.entityTile.ui.g) this.f57184c).b);
        }
        q[] qVarArr3 = ((a0) this.b).f89552c;
        int length2 = qVarArr3.length;
        q[] qVarArr4 = new q[length2];
        for (int i4 = 0; i4 < qVarArr3.length; i4++) {
            qVarArr4[i4] = qVarArr3[i4].r((org.bouncycastle.math.ec.m) ((in.swiggy.android.mxn.feature.dineout.entityTile.ui.g) this.f57184c).b);
        }
        a0Var3.f89552c = qVarArr4;
        a0Var3.f89555f = i2;
        q[] qVarArr5 = new q[length2];
        for (int i5 = 0; i5 < length2; i5++) {
            qVarArr5[i5] = qVarArr4[i5].m();
        }
        a0Var3.f89553d = qVarArr5;
        return a0Var3;
    }

    @Override // com.google.android.exoplayer2.extractor.e
    public void k() {
        com.bumptech.glide.util.a aVar = (com.bumptech.glide.util.a) this.f57184c;
        byte[] bArr = com.google.android.exoplayer2.util.x.f19763f;
        aVar.getClass();
        aVar.y(bArr.length, bArr);
    }

    public void l(Object obj, String str) {
        int length = str.length();
        String strValueOf = String.valueOf(obj);
        ((ArrayList) this.b).add(defpackage.w.p(new StringBuilder(length + 1 + strValueOf.length()), str, "=", strValueOf));
    }

    public ICartService m(Restaurant restaurant) {
        ICartServiceProvider iCartServiceProvider = (ICartServiceProvider) this.b;
        String str = restaurant != null ? restaurant.mId : null;
        if (str == null) {
            str = "";
        }
        return CartServiceProviderExtensionsKt.getCartServiceForRestaurant(iCartServiceProvider, str);
    }

    public void n(t tVar) throws CameraAccessExceptionCompat {
        CameraDevice cameraDevice = (CameraDevice) this.b;
        cameraDevice.getClass();
        s sVar = tVar.f998a;
        sVar.f().getClass();
        List listB = sVar.b();
        if (listB == null) {
            com.google.gson.internal.c.t("Invalid output configurations");
            return;
        }
        if (sVar.getExecutor() == null) {
            com.google.gson.internal.c.t("Invalid executor");
            return;
        }
        String id = cameraDevice.getId();
        Iterator it = listB.iterator();
        while (it.hasNext()) {
            String strD = ((androidx.camera.camera2.internal.compat.params.i) it.next()).f986a.d();
            if (strD != null && !strD.isEmpty()) {
                in.swiggy.android.instamart_widgets.di.b.h0("CameraDeviceCompat", androidx.camera.camera2.internal.l.q("Camera ", id, ": Camera doesn't support physicalCameraId ", strD, ". Ignoring."));
            }
        }
        androidx.camera.camera2.internal.compat.h hVar = new androidx.camera.camera2.internal.compat.h(sVar.getExecutor(), sVar.f());
        List listB2 = sVar.b();
        o oVar = (o) this.f57184c;
        oVar.getClass();
        Handler handler = oVar.f978a;
        androidx.camera.camera2.internal.compat.params.h hVarD = sVar.d();
        try {
            if (hVarD != null) {
                InputConfiguration inputConfiguration = hVarD.f985a.f984a;
                inputConfiguration.getClass();
                cameraDevice.createReprocessableCaptureSessionByConfigurations(inputConfiguration, t.a(listB2), hVar, handler);
            } else {
                if (sVar.e() != 1) {
                    cameraDevice.createCaptureSessionByOutputConfigurations(t.a(listB2), hVar, handler);
                    return;
                }
                ArrayList arrayList = new ArrayList(listB2.size());
                Iterator it2 = listB2.iterator();
                while (it2.hasNext()) {
                    arrayList.add(((OutputConfiguration) ((androidx.camera.camera2.internal.compat.params.i) it2.next()).f986a.c()).getSurface());
                }
                cameraDevice.createConstrainedHighSpeedCaptureSession(arrayList, hVar, handler);
            }
        } catch (CameraAccessException e2) {
            throw new CameraAccessExceptionCompat(e2);
        }
    }

    public void o(MutableLiveData mutableLiveData) {
        mutableLiveData.getClass();
        mutableLiveData.observe((MenuV4CouponCardBottomSheetFragment) this.f57184c, new in.swiggy.android.commons.utils.m(new in.swiggy.android.menupage.service.a(this, 2)));
    }

    @Override // androidx.camera.core.impl.utils.futures.c
    public void onFailure(Throwable th) {
        int i2 = ((androidx.camera.core.processing.m) this.b).f1805f;
        if (i2 == 2 && (th instanceof CancellationException)) {
            in.swiggy.android.instamart_widgets.di.b.s("SurfaceProcessorNode", "Downstream VideoCapture failed to provide Surface.");
        } else {
            in.swiggy.android.instamart_widgets.di.b.i0("SurfaceProcessorNode", "Downstream node failed to provide Surface. Target: ".concat(in.swiggy.android.dovoucher.di.a.k(i2)), th);
        }
    }

    @Override // androidx.camera.core.impl.utils.futures.c
    public void onSuccess(Object obj) {
        androidx.camera.core.processing.n nVar = (androidx.camera.core.processing.n) obj;
        nVar.getClass();
        try {
            ((androidx.camera.core.processing.d) ((org.jose4j.jwa.e) this.f57184c).b).b(nVar);
        } catch (ProcessingException e2) {
            in.swiggy.android.instamart_widgets.di.b.v("SurfaceProcessorNode", "Failed to send SurfaceOutput to SurfaceProcessor.", e2);
        }
    }

    @Override // org.mobilenativefoundation.store.cache5.l
    public Object poll() {
        org.mobilenativefoundation.store.cache5.d dVar;
        org.mobilenativefoundation.store.cache5.d dVar2;
        kotlinx.atomicfu.c cVar = (kotlinx.atomicfu.c) this.b;
        do {
            dVar = (org.mobilenativefoundation.store.cache5.d) cVar.f87604a;
            dVar2 = (org.mobilenativefoundation.store.cache5.d) dVar.b.f87604a;
            if (dVar2 == null) {
                return null;
            }
        } while (!((kotlinx.atomicfu.c) this.b).a(dVar, dVar2));
        return dVar2.f90394a;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0093 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:26:0x0096  */
    /* JADX WARN: Code duplicated, block: B:28:0x009a  */
    /* JADX WARN: Code duplicated, block: B:33:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:36:0x00c9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:37:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:38:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:41:0x00de  */
    public coil3.request.l q(coil3.request.f fVar, coil3.size.f fVar2) {
        Context context;
        coil3.size.f fVar3;
        boolean z;
        boolean z2;
        LinkedHashMap linkedHashMap;
        Context context2 = fVar.f13807a;
        Scale scale = fVar.q;
        Precision precision = fVar.r;
        okio.o oVar = fVar.f13810e;
        CachePolicy cachePolicy = fVar.f13815j;
        CachePolicy cachePolicy2 = fVar.f13816k;
        CachePolicy cachePolicy3 = fVar.f13817l;
        androidx.core.view.accessibility.d dVar = coil3.request.h.b;
        Bitmap.Config config = (Bitmap.Config) in.swiggy.android.feature.home.bookinghud.f.u(fVar, dVar);
        androidx.core.view.accessibility.d dVar2 = coil3.request.h.f13827g;
        boolean zBooleanValue = ((Boolean) in.swiggy.android.feature.home.bookinghud.f.u(fVar, dVar2)).booleanValue();
        androidx.core.view.accessibility.d dVar3 = coil3.request.g.f13819a;
        boolean z3 = ((List) in.swiggy.android.feature.home.bookinghud.f.u(fVar, dVar3)).isEmpty() || kotlin.collections.x.u(coil3.util.l.f13891a, (Bitmap.Config) in.swiggy.android.feature.home.bookinghud.f.u(fVar, dVar));
        if (d0.y((Bitmap.Config) in.swiggy.android.feature.home.bookinghud.f.u(fVar, dVar))) {
            if (!d0.y((Bitmap.Config) in.swiggy.android.feature.home.bookinghud.f.u(fVar, dVar)) || ((Boolean) in.swiggy.android.feature.home.bookinghud.f.u(fVar, coil3.request.h.f13826f)).booleanValue()) {
                context = context2;
                fVar3 = fVar2;
                if (((coil3.util.e) this.f57184c).a(fVar3)) {
                }
                if (z3 || !z) {
                    config = Bitmap.Config.ARGB_8888;
                }
                if (zBooleanValue || !((List) in.swiggy.android.feature.home.bookinghud.f.u(fVar, dVar3)).isEmpty() || config == Bitmap.Config.ALPHA_8) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                linkedHashMap = new LinkedHashMap(p0.k(fVar.u.n.f13608a, fVar.s.f13608a));
                if (config != ((Bitmap.Config) in.swiggy.android.feature.home.bookinghud.f.u(fVar, dVar))) {
                    if (config != null) {
                        linkedHashMap.put(dVar, config);
                    } else {
                        linkedHashMap.remove(dVar);
                    }
                }
                if (z2 != ((Boolean) in.swiggy.android.feature.home.bookinghud.f.u(fVar, dVar2)).booleanValue()) {
                    linkedHashMap.put(dVar2, Boolean.valueOf(z2));
                }
                return new coil3.request.l(context, fVar3, scale, precision, null, oVar, cachePolicy, cachePolicy2, cachePolicy3, new coil3.i(in.swiggy.android.orderdetails.utils.b.k0(linkedHashMap)));
            }
            context = context2;
            fVar3 = fVar2;
            z = false;
            if (z3) {
                config = Bitmap.Config.ARGB_8888;
            } else {
                config = Bitmap.Config.ARGB_8888;
            }
            if (zBooleanValue) {
                z2 = false;
            } else {
                z2 = false;
            }
            linkedHashMap = new LinkedHashMap(p0.k(fVar.u.n.f13608a, fVar.s.f13608a));
            if (config != ((Bitmap.Config) in.swiggy.android.feature.home.bookinghud.f.u(fVar, dVar))) {
                if (config != null) {
                    linkedHashMap.put(dVar, config);
                } else {
                    linkedHashMap.remove(dVar);
                }
            }
            if (z2 != ((Boolean) in.swiggy.android.feature.home.bookinghud.f.u(fVar, dVar2)).booleanValue()) {
                linkedHashMap.put(dVar2, Boolean.valueOf(z2));
            }
            return new coil3.request.l(context, fVar3, scale, precision, null, oVar, cachePolicy, cachePolicy2, cachePolicy3, new coil3.i(in.swiggy.android.orderdetails.utils.b.k0(linkedHashMap)));
        }
        context = context2;
        fVar3 = fVar2;
        z = true;
        if (z3) {
            config = Bitmap.Config.ARGB_8888;
        } else {
            config = Bitmap.Config.ARGB_8888;
        }
        if (zBooleanValue) {
            z2 = false;
        } else {
            z2 = false;
        }
        linkedHashMap = new LinkedHashMap(p0.k(fVar.u.n.f13608a, fVar.s.f13608a));
        if (config != ((Bitmap.Config) in.swiggy.android.feature.home.bookinghud.f.u(fVar, dVar))) {
            if (config != null) {
                linkedHashMap.put(dVar, config);
            } else {
                linkedHashMap.remove(dVar);
            }
        }
        if (z2 != ((Boolean) in.swiggy.android.feature.home.bookinghud.f.u(fVar, dVar2)).booleanValue()) {
            linkedHashMap.put(dVar2, Boolean.valueOf(z2));
        }
        return new coil3.request.l(context, fVar3, scale, precision, null, oVar, cachePolicy, cachePolicy2, cachePolicy3, new coil3.i(in.swiggy.android.orderdetails.utils.b.k0(linkedHashMap)));
    }

    public void r(com.moengage.core.internal.model.logging.c cVar) {
        Context context = (Context) this.b;
        com.moengage.core.internal.model.t tVar = (com.moengage.core.internal.model.t) this.f57184c;
        tVar.getClass();
        com.moengage.core.internal.h.f(context, tVar).b.d0(cVar);
    }

    @Override // in.swiggy.android.dls.imageloading.b
    public void s(Drawable drawable) {
        switch (this.f57183a) {
            case 16:
                in.swiggy.android.compose.search.result.overlays.d0.c((Ref$BooleanRef) this.b, (h1) this.f57184c, drawable);
                break;
            default:
                ((BaseAddressSelectorItem) this.b).m((AppCompatImageView) this.f57184c);
                break;
        }
    }

    public void t(String str) {
        Context context = (Context) this.b;
        com.moengage.core.internal.model.t tVar = (com.moengage.core.internal.model.t) this.f57184c;
        tVar.getClass();
        ((com.moengage.core.internal.model.database.a) com.moengage.core.internal.h.f(context, tVar).b.f7781e).f24296a.putString("sdk_debugger_session_id", str);
    }

    @Override // com.google.android.gms.tasks.h
    public Task then(Object obj) {
        com.google.android.play.core.integrity.m mVar = (com.google.android.play.core.integrity.m) this.b;
        return com.bumptech.glide.d.J(new com.google.android.play.core.integrity.w(mVar.b, ((y) this.f57184c).f22720a, ((Long) obj).longValue()));
    }

    public String toString() {
        switch (this.f57183a) {
            case 9:
                StringBuilder sb = new StringBuilder(100);
                sb.append(this.f57184c.getClass().getSimpleName());
                sb.append('{');
                ArrayList arrayList = (ArrayList) this.b;
                int size = arrayList.size();
                for (int i2 = 0; i2 < size; i2++) {
                    sb.append((String) arrayList.get(i2));
                    if (i2 < size - 1) {
                        sb.append(", ");
                    }
                }
                sb.append('}');
                return sb.toString();
            default:
                return super.toString();
        }
    }

    @Override // in.swiggy.android.dls.imageloading.b
    public void u() {
        switch (this.f57183a) {
            case 16:
                in.swiggy.android.compose.search.result.overlays.d0.c((Ref$BooleanRef) this.b, (h1) this.f57184c, null);
                break;
            default:
                ((BaseAddressSelectorItem) this.b).m((AppCompatImageView) this.f57184c);
                break;
        }
    }

    @Override // com.swiggy.android.dw.schema.mutator.a
    public m1 v() {
        h0 h0Var = (h0) this.b;
        h0 h0Var2 = (h0) this.f57184c;
        if (h0Var2 == null) {
            return h0Var;
        }
        h0 h0Var3 = new h0(h0Var2.b, null, 30);
        return h0.c(h0Var, null, in.swiggy.android.widget.multisizemxn.item.n.u(h0Var.f26037c, h0Var2.f26037c, h0Var3.f26037c), (String) in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.B(h0Var.f26038d, h0Var2.f26038d, null), (String) in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.B(h0Var.f26039e, h0Var2.f26039e, h0Var3.f26039e), ((Number) in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.B(Integer.valueOf(h0Var.f26040f), Integer.valueOf(h0Var2.f26040f), 1)).intValue(), 1);
    }

    public coil3.request.l w(coil3.request.l lVar) {
        boolean z;
        coil3.i iVar = lVar.f13838j;
        androidx.core.view.accessibility.d dVar = coil3.request.h.b;
        if (!d0.y((Bitmap.Config) in.swiggy.android.feature.home.bookinghud.f.v(lVar, dVar)) || ((coil3.util.e) this.f57184c).c()) {
            z = false;
        } else {
            iVar.getClass();
            LinkedHashMap linkedHashMapS = p0.s(iVar.f13608a);
            Bitmap.Config config = Bitmap.Config.ARGB_8888;
            if (config != null) {
                linkedHashMapS.put(dVar, config);
            } else {
                linkedHashMapS.remove(dVar);
            }
            iVar = new coil3.i(in.swiggy.android.orderdetails.utils.b.k0(linkedHashMapS));
            z = true;
        }
        return z ? new coil3.request.l(lVar.f13830a, lVar.b, lVar.f13831c, lVar.f13832d, lVar.f13833e, lVar.f13834f, lVar.f13835g, lVar.f13836h, lVar.f13837i, iVar) : lVar;
    }

    private final void p() {
    }

    @Override // androidx.constraintlayout.motion.widget.x
    public void b(MotionLayout motionLayout) {
    }

    @Override // androidx.constraintlayout.motion.widget.x
    public void j(MotionLayout motionLayout) {
    }

    public /* synthetic */ m(Object obj) {
        this.f57183a = 9;
        c0.i(obj);
        this.f57184c = obj;
        this.b = new ArrayList();
    }

    public m(View[] viewArr, View view) {
        this.f57183a = 19;
        this.b = view;
        this.f57184c = kotlin.collections.x.T(viewArr);
    }

    public m(h0 h0Var, h0 h0Var2) {
        this.f57183a = 13;
        h0Var.getClass();
        this.b = h0Var;
        this.f57184c = h0Var2;
    }

    public m(Context context) {
        this.f57183a = 14;
        context.getClass();
        this.b = context;
        this.f57184c = LazyKt.lazy(new com.moengage.richnotification.internal.builder.e(this, 13));
    }

    public m(in.swiggy.android.dodigitalmenu.repository.a aVar, in.swiggy.android.swiggylynx.plugin.dinersCart.i iVar) {
        this.f57183a = 18;
        iVar.getClass();
        this.b = aVar;
        this.f57184c = iVar;
    }

    public m(ICartServiceProvider iCartServiceProvider, in.swiggy.android.listingkit.interfaces.x xVar) {
        this.f57183a = 23;
        iCartServiceProvider.getClass();
        xVar.getClass();
        this.b = iCartServiceProvider;
        this.f57184c = xVar;
    }

    public m(Context context, com.moengage.core.internal.model.t tVar) {
        this.f57183a = 12;
        tVar.getClass();
        this.b = context;
        this.f57184c = tVar;
    }

    public m(coil3.o oVar) {
        Object fVar;
        this.f57183a = 5;
        this.b = oVar;
        int i2 = Build.VERSION.SDK_INT;
        boolean z = false;
        if (i2 < 26) {
            boolean z2 = coil3.util.f.f13887a;
        } else {
            if (!coil3.util.f.f13887a) {
                if (i2 != 26 && i2 != 27) {
                    fVar = new androidx.camera.camera2.internal.compat.workaround.f(true, z);
                } else {
                    fVar = new coil3.util.h();
                }
            }
            this.f57184c = fVar;
        }
        fVar = new androidx.camera.camera2.internal.compat.workaround.f(z, z);
        this.f57184c = fVar;
    }

    public m(CameraDevice cameraDevice, o oVar) {
        this.f57183a = 1;
        cameraDevice.getClass();
        this.b = cameraDevice;
        this.f57184c = oVar;
    }

    public m(com.google.android.exoplayer2.util.w wVar) {
        this.f57183a = 7;
        this.b = wVar;
        this.f57184c = new com.bumptech.glide.util.a();
    }

    public m(org.jose4j.jwa.e eVar, androidx.camera.core.processing.m mVar) {
        this.f57183a = 2;
        this.f57184c = eVar;
        this.b = mVar;
    }

    public /* synthetic */ m(int i2, Object obj, Object obj2) {
        this.f57183a = i2;
        this.b = obj;
        this.f57184c = obj2;
    }

    public m(com.google.android.exoplayer2.source.rtsp.m mVar) {
        this.f57183a = 8;
        this.f57184c = mVar;
        this.b = com.google.android.exoplayer2.util.x.l(null);
    }

    public m(int i2) {
        this.f57183a = i2;
        switch (i2) {
            case 28:
                kotlinx.atomicfu.c cVarF = _COROUTINE.a.f(new org.mobilenativefoundation.store.cache5.d(null));
                this.b = cVarF;
                this.f57184c = _COROUTINE.a.f(cVarF.f87604a);
                break;
        }
    }

    public m(w1 w1Var, j1 j1Var, x2 x2Var) {
        this.f57183a = 17;
        this.b = w1Var;
        this.f57184c = x2Var;
    }
}
