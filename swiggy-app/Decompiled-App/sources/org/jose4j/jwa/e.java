package org.jose4j.jwa;

import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.net.Uri;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.text.Editable;
import android.text.Selection;
import android.text.TextPaint;
import android.util.Size;
import android.util.SparseArray;
import android.view.KeyEvent;
import androidx.appcompat.app.AppCompatActivity;
import androidx.camera.camera2.internal.compat.quirk.ExcludedSupportedSizesQuirk;
import androidx.camera.camera2.internal.compat.quirk.ExtraSupportedOutputSizeQuirk;
import androidx.camera.core.impl.utils.futures.j;
import androidx.camera.core.processing.m;
import androidx.collection.p0;
import androidx.collection.w0;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.y2;
import androidx.compose.ui.text.b1;
import androidx.compose.ui.text.s0;
import androidx.compose.ui.text.style.k;
import androidx.databinding.ObservableArrayList;
import androidx.emoji2.text.o;
import androidx.emoji2.text.q;
import androidx.emoji2.text.x;
import androidx.fragment.app.FragmentActivity;
import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import com.bumptech.glide.load.engine.bitmap_recycle.h;
import com.bumptech.glide.load.resource.bitmap.u;
import com.bumptech.glide.load.resource.bitmap.v;
import com.google.android.exoplayer2.extractor.ts.d0;
import com.google.android.exoplayer2.extractor.ts.z;
import com.google.android.exoplayer2.n0;
import com.google.android.exoplayer2.o0;
import com.google.android.exoplayer2.source.UnrecognizedInputFormatException;
import com.google.android.exoplayer2.source.x0;
import com.google.android.exoplayer2.util.w;
import com.google.android.gms.cloudmessaging.l;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.play.core.splitinstall.internal.n;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.moengage.core.internal.model.t;
import com.newrelic.agent.android.instrumentation.BitmapFactoryInstrumentation;
import com.swiggy.android.dw.schema.model.v2.k1;
import com.swiggy.android.dw.schema.model.v2.m1;
import com.swiggy.android.dw.schema.model.v2.t0;
import com.swiggy.android.dw.schema.properties.h5;
import in.juspay.airborne.ota.Constants;
import in.swiggy.android.commonsui.ui.arch.BaseFragment;
import in.swiggy.android.commonsui.ui.fragment.CustomDialogV4;
import in.swiggy.android.dish.dishviewmodels.h0;
import in.swiggy.android.feature.collection.CollectionFragment;
import in.swiggy.android.feature.collection.k0;
import in.swiggy.android.mvvm.home.e1;
import in.swiggy.android.perfkit.jankstats.internal.i;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.r;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.zip.ZipFile;
import kotlin.collections.b0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import org.bouncycastle.crypto.digests.Blake2xsDigest;
import org.jose4j.lang.InvalidAlgorithmException;

/* JADX INFO: loaded from: classes8.dex */
public final class e implements u, z, OnCompleteListener, com.google.android.play.core.splitcompat.d, n, com.swiggy.android.dw.schema.mutator.a, in.swiggy.android.menucommons.intefaces.d, in.swiggy.android.commonsui.ui.fragment.f, in.swiggy.android.dls.imageloading.b, com.google.android.gms.ads.nativead.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f90185a;
    public Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f90186c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f90187d;

    public e(int i2) {
        this.f90185a = i2;
        switch (i2) {
            case 21:
                this.b = new ArrayList();
                this.f90186c = "";
                this.f90187d = new s0(0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, Blake2xsDigest.UNKNOWN_DIGEST_LENGTH);
                break;
            default:
                long[] jArr = w0.f2204a;
                this.b = new p0();
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:9:0x001c  */
    public static final void b(e eVar) {
        boolean z;
        ObservableArrayList observableArrayList;
        in.swiggy.android.nux.databinding.n nVar = (in.swiggy.android.nux.databinding.n) eVar.b;
        boolean zHasFocus = nVar.z.hasFocus();
        in.swiggy.android.nux.login.f fVar = nVar.M;
        if (fVar != null && (observableArrayList = fVar.p1) != null) {
            z = observableArrayList.isEmpty() ^ true;
        }
        nVar.B.setVisibility((zHasFocus && z) ? 0 : 8);
    }

    public static boolean n(Editable editable, KeyEvent keyEvent, boolean z) {
        x[] xVarArr;
        if (KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState())) {
            int selectionStart = Selection.getSelectionStart(editable);
            int selectionEnd = Selection.getSelectionEnd(editable);
            if (selectionStart != -1 && selectionEnd != -1 && selectionStart == selectionEnd && (xVarArr = (x[]) editable.getSpans(selectionStart, selectionEnd, x.class)) != null && xVarArr.length > 0) {
                for (x xVar : xVarArr) {
                    int spanStart = editable.getSpanStart(xVar);
                    int spanEnd = editable.getSpanEnd(xVar);
                    if ((z && spanStart == selectionStart) || ((!z && spanEnd == selectionStart) || (selectionStart > spanStart && selectionStart < spanEnd))) {
                        editable.delete(spanStart, spanEnd);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static boolean w(androidx.emoji2.viewsintegration.b bVar, Editable editable, int i2, int i3, boolean z) {
        int iMin;
        if (editable != null && i2 >= 0 && i3 >= 0) {
            int selectionStart = Selection.getSelectionStart(editable);
            int selectionEnd = Selection.getSelectionEnd(editable);
            if (selectionStart != -1 && selectionEnd != -1 && selectionStart == selectionEnd) {
                if (z) {
                    int iMax = Math.max(i2, 0);
                    int length = editable.length();
                    if (selectionStart >= 0 && length >= selectionStart && iMax >= 0) {
                        loop0: while (true) {
                            boolean z2 = false;
                            while (true) {
                                if (iMax == 0) {
                                    break loop0;
                                }
                                selectionStart--;
                                if (selectionStart < 0) {
                                    if (!z2) {
                                        selectionStart = 0;
                                        break loop0;
                                    }
                                    break loop0;
                                }
                                char cCharAt = editable.charAt(selectionStart);
                                if (z2) {
                                    if (Character.isHighSurrogate(cCharAt)) {
                                        iMax--;
                                    }
                                } else if (!Character.isSurrogate(cCharAt)) {
                                    iMax--;
                                } else if (!Character.isHighSurrogate(cCharAt)) {
                                    z2 = true;
                                }
                                selectionStart = -1;
                                break loop0;
                            }
                        }
                    }
                    selectionStart = -1;
                    break loop0;
                    int iMax2 = Math.max(i3, 0);
                    iMin = editable.length();
                    if (selectionEnd >= 0 && iMin >= selectionEnd && iMax2 >= 0) {
                        loop2: while (true) {
                            boolean z3 = false;
                            while (true) {
                                if (iMax2 != 0) {
                                    if (selectionEnd >= iMin) {
                                        if (!z3) {
                                            break loop2;
                                        }
                                        break loop2;
                                    }
                                    char cCharAt2 = editable.charAt(selectionEnd);
                                    if (z3) {
                                        if (Character.isLowSurrogate(cCharAt2)) {
                                            iMax2--;
                                            selectionEnd++;
                                        }
                                    } else if (!Character.isSurrogate(cCharAt2)) {
                                        iMax2--;
                                        selectionEnd++;
                                    } else if (!Character.isLowSurrogate(cCharAt2)) {
                                        selectionEnd++;
                                        z3 = true;
                                    }
                                    iMin = -1;
                                    break loop2;
                                }
                                iMin = selectionEnd;
                                break loop2;
                            }
                        }
                    }
                    iMin = -1;
                    break loop2;
                    if (selectionStart != -1 && iMin != -1) {
                    }
                } else {
                    selectionStart = Math.max(selectionStart - i2, 0);
                    iMin = Math.min(selectionEnd + i3, editable.length());
                }
                x[] xVarArr = (x[]) editable.getSpans(selectionStart, iMin, x.class);
                if (xVarArr != null && xVarArr.length > 0) {
                    for (x xVar : xVarArr) {
                        int spanStart = editable.getSpanStart(xVar);
                        int spanEnd = editable.getSpanEnd(xVar);
                        selectionStart = Math.min(spanStart, selectionStart);
                        iMin = Math.max(spanEnd, iMin);
                    }
                    int iMax3 = Math.max(selectionStart, 0);
                    int iMin2 = Math.min(iMin, editable.length());
                    bVar.beginBatchEdit();
                    editable.delete(iMax3, iMin2);
                    bVar.endBatchEdit();
                    return true;
                }
            }
        }
        return false;
    }

    public void A() {
        t tVar = (t) this.b;
        Cursor cursorB = null;
        try {
            com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new androidx.navigationevent.compose.c(this, 24), 7);
            cursorB = ((com.moengage.core.internal.storage.database.g) this.f90186c).b("ULINK_DATA_POINTS", new l(com.moengage.core.internal.storage.database.contract.a.f24583d, null, null, 0, 60));
            if (cursorB != null && cursorB.moveToFirst()) {
                do {
                    ((com.moengage.core.internal.storage.database.g) this.f90187d).a("ULINK_DATA_POINTS", com.google.android.gms.measurement.internal.x.u(com.google.android.gms.measurement.internal.x.p(cursorB)));
                } while (cursorB.moveToNext());
            }
            com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new androidx.navigationevent.compose.c(this, 25), 7);
            if (cursorB != null) {
                cursorB.close();
            }
        } catch (Throwable th) {
            try {
                com.moengage.core.internal.logger.g.a(tVar.a(), 1, th, null, new androidx.navigationevent.compose.c(this, 26), 4);
            } finally {
                if (cursorB != null) {
                    cursorB.close();
                }
            }
        }
    }

    public void C(boolean z) {
        FragmentActivity activity;
        FragmentActivity activity2;
        BaseFragment baseFragment = (BaseFragment) this.b;
        if (Intrinsics.e((Boolean) this.f90187d, Boolean.valueOf(z))) {
            return;
        }
        this.f90187d = Boolean.valueOf(z);
        in.swiggy.android.dochatbot.databinding.b bVar = (in.swiggy.android.dochatbot.databinding.b) this.f90186c;
        if (z) {
            if (bVar == null || (activity2 = baseFragment.getActivity()) == null) {
                return;
            }
            ((i) bVar.b).x(activity2);
            return;
        }
        if (bVar == null || (activity = baseFragment.getActivity()) == null) {
            return;
        }
        ((i) bVar.b).x(activity);
    }

    public Object D(CharSequence charSequence, int i2, int i3, int i4, boolean z, o oVar) {
        int i5;
        char c2;
        androidx.emoji.text.g gVar = new androidx.emoji.text.g((androidx.emoji2.text.t) ((androidx.appcompat.view.f) this.f90186c).f370d, 1);
        int iCodePointAt = Character.codePointAt(charSequence, i2);
        boolean zB = true;
        int i6 = 0;
        int iCharCount = i2;
        loop0: while (true) {
            i5 = iCharCount;
            while (true) {
                if (iCharCount < i3 && i6 < i4 && zB) {
                    SparseArray sparseArray = ((androidx.emoji2.text.t) gVar.f10542f).f10598a;
                    androidx.emoji2.text.t tVar = sparseArray == null ? null : (androidx.emoji2.text.t) sparseArray.get(iCodePointAt);
                    if (gVar.b == 2) {
                        if (tVar != null) {
                            gVar.f10542f = tVar;
                            gVar.f10540d++;
                        } else {
                            if (iCodePointAt == 65038) {
                                gVar.e();
                            } else if (iCodePointAt != 65039) {
                                androidx.emoji2.text.t tVar2 = (androidx.emoji2.text.t) gVar.f10542f;
                                if (tVar2.b != null) {
                                    if (gVar.f10540d != 1) {
                                        gVar.f10543g = tVar2;
                                        gVar.e();
                                    } else if (gVar.f()) {
                                        gVar.f10543g = (androidx.emoji2.text.t) gVar.f10542f;
                                        gVar.e();
                                    } else {
                                        gVar.e();
                                    }
                                    c2 = 3;
                                } else {
                                    gVar.e();
                                }
                            }
                            c2 = 1;
                        }
                        c2 = 2;
                    } else if (tVar == null) {
                        gVar.e();
                        c2 = 1;
                    } else {
                        gVar.b = 2;
                        gVar.f10542f = tVar;
                        gVar.f10540d = 1;
                        c2 = 2;
                    }
                    gVar.f10539c = iCodePointAt;
                    if (c2 == 1) {
                        iCharCount = Character.charCount(Character.codePointAt(charSequence, i5)) + i5;
                        if (iCharCount >= i3) {
                            break;
                        }
                        iCodePointAt = Character.codePointAt(charSequence, iCharCount);
                        break;
                    }
                    if (c2 == 2) {
                        int iCharCount2 = Character.charCount(iCodePointAt) + iCharCount;
                        if (iCharCount2 < i3) {
                            iCodePointAt = Character.codePointAt(charSequence, iCharCount2);
                        }
                        iCharCount = iCharCount2;
                    } else if (c2 == 3) {
                        if (!z && x(charSequence, i5, iCharCount, ((androidx.emoji2.text.t) gVar.f10543g).b)) {
                            break;
                        }
                        zB = oVar.b(charSequence, i5, iCharCount, ((androidx.emoji2.text.t) gVar.f10543g).b);
                        i6++;
                        break;
                    }
                } else {
                    break loop0;
                }
            }
        }
        if (gVar.b == 2 && ((androidx.emoji2.text.t) gVar.f10542f).b != null && ((gVar.f10540d > 1 || gVar.f()) && i6 < i4 && zB && (z || !x(charSequence, i5, iCharCount, ((androidx.emoji2.text.t) gVar.f10542f).b)))) {
            oVar.b(charSequence, i5, iCharCount, ((androidx.emoji2.text.t) gVar.f10542f).b);
        }
        return oVar.getResult();
    }

    @Override // com.bumptech.glide.load.resource.bitmap.u
    public ImageHeaderParser$ImageType E() throws Throwable {
        List list = (List) this.f90186c;
        com.bumptech.glide.load.data.i iVar = (com.bumptech.glide.load.data.i) this.f90187d;
        h hVar = (h) this.b;
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            com.bumptech.glide.load.c cVar = (com.bumptech.glide.load.c) list.get(i2);
            v vVar = null;
            try {
                v vVar2 = new v(new FileInputStream(iVar.b().getFileDescriptor()), hVar);
                try {
                    ImageHeaderParser$ImageType imageHeaderParser$ImageTypeD = cVar.d(vVar2);
                    vVar2.d();
                    iVar.b();
                    if (imageHeaderParser$ImageTypeD != ImageHeaderParser$ImageType.UNKNOWN) {
                        return imageHeaderParser$ImageTypeD;
                    }
                } catch (Throwable th) {
                    th = th;
                    vVar = vVar2;
                    if (vVar != null) {
                        vVar.d();
                    }
                    iVar.b();
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
        return ImageHeaderParser$ImageType.UNKNOWN;
    }

    public void F(a aVar) {
        boolean zL;
        String str = (String) this.f90186c;
        org.slf4j.b bVar = (org.slf4j.b) this.b;
        String strF = aVar.f();
        try {
            zL = aVar.l();
        } catch (Throwable th) {
            bVar.debug("Unexpected problem checking for availability of " + aVar.f() + " algorithm: " + org.jose4j.lang.b.b(th));
            zL = false;
        }
        if (!zL) {
            bVar.c(strF, "{} is unavailable so will not be registered for {} algorithms.", str);
        } else {
            ((LinkedHashMap) this.f90187d).put(strF, aVar);
            bVar.b("{} registered for {} algorithm {}", aVar, str, strF);
        }
    }

    public void G() {
        s0 s0Var = (s0) this.f90187d;
        List listV = kotlin.collections.x.v(new k[]{s0Var.f8644m, k.f8661d});
        Integer numValueOf = 0;
        int size = listV.size();
        for (int i2 = 0; i2 < size; i2++) {
            numValueOf = Integer.valueOf(numValueOf.intValue() | ((k) ((ArrayList) listV).get(i2)).f8662a);
        }
        this.f90187d = s0.a(s0Var, 0L, 0L, null, null, 0L, new k(numValueOf.intValue()), 61439);
    }

    public void H(b1 b1Var) {
        b1Var.getClass();
        this.f90187d = s0.a((s0) this.f90187d, 0L, b1Var.f8379a.b, null, null, 0L, null, 65533);
    }

    public void I(String str) {
        str.getClass();
        if (((String) this.f90186c).length() > 0) {
            ((ArrayList) this.b).add(new in.swiggy.android.dls.compose.utils.d((String) this.f90186c, (s0) this.f90187d));
        }
        this.f90186c = str;
        this.f90187d = new s0(0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, Blake2xsDigest.UNKNOWN_DIGEST_LENGTH);
    }

    @Override // com.google.android.exoplayer2.extractor.ts.z
    public void a(w wVar, com.google.android.exoplayer2.extractor.l lVar, d0 d0Var) {
        this.f90186c = wVar;
        d0Var.a();
        d0Var.b();
        com.google.android.exoplayer2.extractor.v vVarY = lVar.y(d0Var.f17579c, 5);
        this.f90187d = vVarY;
        vVarY.b((o0) this.b);
    }

    @Override // in.swiggy.android.commonsui.ui.fragment.f
    public void c() {
        Context applicationContext;
        switch (this.f90185a) {
            case 18:
                ((CustomDialogV4) this.b).dismiss();
                in.swiggy.android.commonsui.notificationpermission.a aVar = (in.swiggy.android.commonsui.notificationpermission.a) this.f90186c;
                AppCompatActivity appCompatActivity = (AppCompatActivity) this.f90187d;
                aVar.getClass();
                Intent intent = new Intent();
                intent.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
                intent.setData(Uri.fromParts(Constants.PACKAGE_DIR_NAME, (appCompatActivity == null || (applicationContext = appCompatActivity.getApplicationContext()) == null) ? null : applicationContext.getPackageName(), null));
                if (appCompatActivity != null) {
                    try {
                        appCompatActivity.startActivityForResult(intent, 101);
                    } catch (Throwable th) {
                        in.swiggy.android.commons.utils.w.l(in.swiggy.android.commonsui.notificationpermission.a.b, th);
                        return;
                    }
                }
                break;
            case 22:
                CollectionFragment collectionFragment = (CollectionFragment) this.b;
                h0.V(collectionFragment.C1(), ((k0) collectionFragment.u1()).Y1, (String) this.f90186c);
                break;
            default:
                ((in.swiggy.android.foodcartcommons.services.b) this.f90187d).N((MenuItem) this.b, (Restaurant) this.f90186c, null, MenuItem.NON_VEG);
                break;
        }
    }

    @Override // com.google.android.exoplayer2.extractor.ts.z
    public void d(com.bumptech.glide.util.a aVar) {
        long jC;
        long j2;
        com.google.android.exoplayer2.util.c.j((w) this.f90186c);
        int i2 = com.google.android.exoplayer2.util.x.f19759a;
        w wVar = (w) this.f90186c;
        synchronized (wVar) {
            try {
                long j3 = wVar.f19757c;
                jC = j3 != -9223372036854775807L ? j3 + wVar.b : wVar.c();
            } catch (Throwable th) {
                throw th;
            }
        }
        w wVar2 = (w) this.f90186c;
        synchronized (wVar2) {
            j2 = wVar2.b;
        }
        if (jC == -9223372036854775807L || j2 == -9223372036854775807L) {
            return;
        }
        o0 o0Var = (o0) this.b;
        if (j2 != o0Var.p) {
            n0 n0VarA = o0Var.a();
            n0VarA.o = j2;
            o0 o0Var2 = new o0(n0VarA);
            this.b = o0Var2;
            ((com.google.android.exoplayer2.extractor.v) this.f90187d).b(o0Var2);
        }
        int iA = aVar.a();
        ((com.google.android.exoplayer2.extractor.v) this.f90187d).c(iA, aVar);
        ((com.google.android.exoplayer2.extractor.v) this.f90187d).e(jC, 1, iA, 0, null);
    }

    @Override // in.swiggy.android.commonsui.ui.fragment.f
    public void e() {
        switch (this.f90185a) {
            case 18:
                break;
            case 22:
                CollectionFragment collectionFragment = (CollectionFragment) this.b;
                h0.V(collectionFragment.C1(), ((k0) collectionFragment.u1()).Y1, (String) this.f90187d);
                FragmentActivity activity = collectionFragment.getActivity();
                if (activity != null) {
                    activity.finish();
                }
                break;
            default:
                ((in.swiggy.android.foodcartcommons.services.b) this.f90187d).f51321m = false;
                break;
        }
    }

    @Override // com.google.android.play.core.splitcompat.d
    public void f(ZipFile zipFile, HashSet hashSet) {
        HashSet hashSet2 = (HashSet) this.b;
        com.google.android.play.core.splitcompat.g gVar = (com.google.android.play.core.splitcompat.g) this.f90187d;
        com.google.android.play.core.splitcompat.b bVar = (com.google.android.play.core.splitcompat.b) this.f90186c;
        HashSet hashSet3 = new HashSet();
        gVar.c(bVar, hashSet, new in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a(hashSet3, bVar, zipFile, false, 14));
        hashSet2.addAll(hashSet3);
    }

    public void g(kotlin.jvm.internal.f fVar, Function1 function1, Function1 function2, androidx.compose.runtime.internal.f fVar2) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.f90187d;
        if (linkedHashMap.containsKey(fVar)) {
            kotlinx.io.a.j("An `entry` with the same `clazz` has already been added: ", 46, fVar.f());
        } else {
            linkedHashMap.put(fVar, new androidx.navigation3.runtime.d(fVar, function1, function2, fVar2));
        }
    }

    @Override // com.bumptech.glide.load.resource.bitmap.u
    public Bitmap h(BitmapFactory.Options options) {
        return BitmapFactoryInstrumentation.decodeFileDescriptor(((com.bumptech.glide.load.data.i) this.f90187d).b().getFileDescriptor(), null, options);
    }

    public androidx.compose.ui.text.h j() {
        ArrayList<in.swiggy.android.dls.compose.utils.d> arrayList = (ArrayList) this.b;
        if (((String) this.f90186c).length() > 0) {
            arrayList.add(new in.swiggy.android.dls.compose.utils.d((String) this.f90186c, (s0) this.f90187d));
        }
        androidx.compose.ui.text.d dVar = new androidx.compose.ui.text.d();
        for (in.swiggy.android.dls.compose.utils.d dVar2 : arrayList) {
            int i2 = dVar.i(dVar2.b);
            try {
                dVar.c(dVar2.f44955a);
                dVar.f(i2);
            } catch (Throwable th) {
                dVar.f(i2);
                throw th;
            }
        }
        return dVar.j();
    }

    public void k(long j2) {
        this.f90187d = s0.a((s0) this.f90187d, j2, 0L, null, null, 0L, null, 65534);
    }

    public void l(m mVar, Map.Entry entry) {
        m mVar2 = (m) entry.getValue();
        androidx.camera.core.h hVar = null;
        androidx.camera.core.h hVar2 = new androidx.camera.core.h(mVar.f1806g.f1452a, ((androidx.camera.core.processing.util.b) entry.getKey()).f1829d, mVar.f1802c ? (androidx.camera.core.impl.v) this.f90186c : null, ((androidx.camera.core.processing.util.b) entry.getKey()).f1831f, ((androidx.camera.core.processing.util.b) entry.getKey()).f1832g);
        int i2 = ((androidx.camera.core.processing.util.b) entry.getKey()).f1828c;
        mVar2.getClass();
        in.swiggy.android.nux.fragments.b.v();
        mVar2.a();
        in.swiggy.android.feature.logout.a.o(!mVar2.f1809j, "Consumer can only be linked once.");
        mVar2.f1809j = true;
        androidx.camera.core.processing.l lVar = mVar2.f1811l;
        androidx.camera.core.impl.utils.futures.b bVarF = androidx.camera.core.impl.utils.futures.k.f(lVar.c(), new androidx.camera.core.processing.k(mVar2, lVar, i2, hVar2, hVar), in.swiggy.android.dodineoutwidgets.di.a.C());
        bVarF.addListener(new j(0, bVarF, new in.swiggy.android.mndutils.m(this, mVar2)), in.swiggy.android.dodineoutwidgets.di.a.C());
    }

    @Override // com.bumptech.glide.load.resource.bitmap.u
    public int m() throws Throwable {
        List list = (List) this.f90186c;
        com.bumptech.glide.load.data.i iVar = (com.bumptech.glide.load.data.i) this.f90187d;
        h hVar = (h) this.b;
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            com.bumptech.glide.load.c cVar = (com.bumptech.glide.load.c) list.get(i2);
            v vVar = null;
            try {
                v vVar2 = new v(new FileInputStream(iVar.b().getFileDescriptor()), hVar);
                try {
                    int iA = cVar.a(vVar2, hVar);
                    vVar2.d();
                    iVar.b();
                    if (iA != -1) {
                        return iA;
                    }
                } catch (Throwable th) {
                    th = th;
                    vVar = vVar2;
                    if (vVar != null) {
                        vVar.d();
                    }
                    iVar.b();
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
        return -1;
    }

    public a o(String str) throws InvalidAlgorithmException {
        a aVar = (a) ((LinkedHashMap) this.f90187d).get(str);
        if (aVar != null) {
            return aVar;
        }
        StringBuilder sbZ = androidx.camera.camera2.internal.l.z(str, " is an unknown, unsupported or unavailable ");
        sbZ.append((String) this.f90186c);
        sbZ.append(" algorithm (not one of ");
        sbZ.append(r());
        sbZ.append(").");
        throw new InvalidAlgorithmException(sbZ.toString());
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public void onComplete(Task task) {
        com.google.android.gms.cloudmessaging.a aVar = (com.google.android.gms.cloudmessaging.a) this.b;
        String str = (String) this.f90186c;
        ScheduledFuture scheduledFuture = (ScheduledFuture) this.f90187d;
        synchronized (aVar.f20529a) {
            aVar.f20529a.remove(str);
        }
        scheduledFuture.cancel(false);
    }

    public Size[] p(int i2) {
        List arrayList;
        ArrayList arrayList2;
        HashMap map = (HashMap) this.f90187d;
        if (map.containsKey(Integer.valueOf(i2))) {
            if (((Size[]) map.get(Integer.valueOf(i2))) == null) {
                return null;
            }
            return (Size[]) ((Size[]) map.get(Integer.valueOf(i2))).clone();
        }
        Size[] outputSizes = ((StreamConfigurationMap) ((e1) this.b).f57568a).getOutputSizes(i2);
        if (outputSizes == null || outputSizes.length == 0) {
            in.swiggy.android.instamart_widgets.di.b.h0("StreamConfigurationMapCompat", "Retrieved output sizes array is null or empty for format " + i2);
            return outputSizes;
        }
        in.swiggy.android.web.intentChooser.a aVar = (in.swiggy.android.web.intentChooser.a) this.f90186c;
        aVar.getClass();
        ArrayList arrayList3 = new ArrayList(Arrays.asList(outputSizes));
        if (((ExtraSupportedOutputSizeQuirk) aVar.b) != null) {
            Size[] sizeArr = (i2 == 34 && "motorola".equalsIgnoreCase(Build.BRAND) && "moto e5 play".equalsIgnoreCase(Build.MODEL)) ? new Size[]{new Size(1440, 1080), new Size(960, 720)} : new Size[0];
            if (sizeArr.length > 0) {
                arrayList3.addAll(Arrays.asList(sizeArr));
            }
        }
        androidx.camera.camera2.internal.compat.workaround.b bVar = (androidx.camera.camera2.internal.compat.workaround.b) aVar.f68555c;
        bVar.getClass();
        if (((ExcludedSupportedSizesQuirk) androidx.camera.camera2.internal.compat.quirk.b.f1028a.b(ExcludedSupportedSizesQuirk.class)) == null) {
            arrayList = new ArrayList();
        } else {
            String str = bVar.b;
            String str2 = Build.BRAND;
            if ("OnePlus".equalsIgnoreCase(str2) && "OnePlus6".equalsIgnoreCase(Build.DEVICE)) {
                arrayList2 = new ArrayList();
                if (str.equals("0") && i2 == 256) {
                    arrayList2.add(new Size(4160, 3120));
                    arrayList2.add(new Size(4000, 3000));
                }
            } else if ("OnePlus".equalsIgnoreCase(str2) && "OnePlus6T".equalsIgnoreCase(Build.DEVICE)) {
                arrayList2 = new ArrayList();
                if (str.equals("0") && i2 == 256) {
                    arrayList2.add(new Size(4160, 3120));
                    arrayList2.add(new Size(4000, 3000));
                }
            } else if ("HUAWEI".equalsIgnoreCase(str2) && "HWANE".equalsIgnoreCase(Build.DEVICE)) {
                arrayList2 = new ArrayList();
                if (str.equals("0") && (i2 == 34 || i2 == 35)) {
                    arrayList2.add(new Size(720, 720));
                    arrayList2.add(new Size(r.ERROR_CODE_BAD_REQUEST, r.ERROR_CODE_BAD_REQUEST));
                }
            } else if (ExcludedSupportedSizesQuirk.c()) {
                arrayList2 = new ArrayList();
                if (str.equals("0")) {
                    if (i2 == 34) {
                        arrayList2.add(new Size(4128, 3096));
                        arrayList2.add(new Size(4128, 2322));
                        arrayList2.add(new Size(3088, 3088));
                        arrayList2.add(new Size(3264, 2448));
                        arrayList2.add(new Size(3264, 1836));
                        arrayList2.add(new Size(Barcode.FORMAT_PDF417, 1536));
                        arrayList2.add(new Size(Barcode.FORMAT_PDF417, 1152));
                        arrayList2.add(new Size(1920, 1080));
                    } else if (i2 == 35) {
                        arrayList2.add(new Size(4128, 2322));
                        arrayList2.add(new Size(3088, 3088));
                        arrayList2.add(new Size(3264, 2448));
                        arrayList2.add(new Size(3264, 1836));
                        arrayList2.add(new Size(Barcode.FORMAT_PDF417, 1536));
                        arrayList2.add(new Size(Barcode.FORMAT_PDF417, 1152));
                        arrayList2.add(new Size(1920, 1080));
                    }
                } else if (str.equals("1") && (i2 == 34 || i2 == 35)) {
                    arrayList2.add(new Size(3264, 2448));
                    arrayList2.add(new Size(3264, 1836));
                    arrayList2.add(new Size(2448, 2448));
                    arrayList2.add(new Size(1920, 1920));
                    arrayList2.add(new Size(Barcode.FORMAT_PDF417, 1536));
                    arrayList2.add(new Size(Barcode.FORMAT_PDF417, 1152));
                    arrayList2.add(new Size(1920, 1080));
                }
            } else if (ExcludedSupportedSizesQuirk.b()) {
                arrayList2 = new ArrayList();
                if (str.equals("0")) {
                    if (i2 == 34) {
                        arrayList2.add(new Size(4128, 3096));
                        arrayList2.add(new Size(4128, 2322));
                        arrayList2.add(new Size(3088, 3088));
                        arrayList2.add(new Size(3264, 2448));
                        arrayList2.add(new Size(3264, 1836));
                        arrayList2.add(new Size(Barcode.FORMAT_PDF417, 1536));
                        arrayList2.add(new Size(Barcode.FORMAT_PDF417, 1152));
                        arrayList2.add(new Size(1920, 1080));
                    } else if (i2 == 35) {
                        arrayList2.add(new Size(Barcode.FORMAT_PDF417, 1536));
                        arrayList2.add(new Size(Barcode.FORMAT_PDF417, 1152));
                        arrayList2.add(new Size(1920, 1080));
                    }
                } else if (str.equals("1") && (i2 == 34 || i2 == 35)) {
                    arrayList2.add(new Size(2576, 1932));
                    arrayList2.add(new Size(2560, 1440));
                    arrayList2.add(new Size(1920, 1920));
                    arrayList2.add(new Size(Barcode.FORMAT_PDF417, 1536));
                    arrayList2.add(new Size(Barcode.FORMAT_PDF417, 1152));
                    arrayList2.add(new Size(1920, 1080));
                }
            } else if ("REDMI".equalsIgnoreCase(str2) && "joyeuse".equalsIgnoreCase(Build.DEVICE)) {
                arrayList2 = new ArrayList();
                if (str.equals("0") && i2 == 256) {
                    arrayList2.add(new Size(9280, 6944));
                }
            } else {
                in.swiggy.android.instamart_widgets.di.b.h0("ExcludedSupportedSizesQuirk", "Cannot retrieve list of supported sizes to exclude on this device.");
                arrayList = Collections.EMPTY_LIST;
            }
            arrayList = arrayList2;
        }
        if (!arrayList.isEmpty()) {
            arrayList3.removeAll(arrayList);
        }
        if (arrayList3.isEmpty()) {
            in.swiggy.android.instamart_widgets.di.b.h0("OutputSizesCorrector", "Sizes array becomes empty after excluding problematic output sizes.");
        }
        Size[] sizeArr2 = (Size[]) arrayList3.toArray(new Size[0]);
        map.put(Integer.valueOf(i2), sizeArr2);
        return (Size[]) sizeArr2.clone();
    }

    @Override // in.swiggy.android.menucommons.intefaces.d
    public void q(int i2, String str) {
        int i3 = this.f90185a;
        str.getClass();
        switch (i3) {
            case 17:
                ((in.swiggy.android.widget.restaurant.card.compose.factory.i) this.f90187d).invoke(in.swiggy.android.menucommons.generator.b.a(new in.swiggy.android.menucommons.generator.a((RestaurantEntity) this.b, (Map) this.f90186c), "swiggy://menu?restaurant_id=" + str + "&subSource=store-selector"));
                break;
            case 24:
                ((in.swiggy.android.widget.rxcards.viewmodels.l) this.f90187d).invoke(in.swiggy.android.menucommons.generator.b.a(new in.swiggy.android.menucommons.generator.a((RestaurantEntity) this.b, (Map) this.f90186c), "swiggy://menu?restaurant_id=" + str + "&subSource=store-selector"));
                break;
            default:
                ((Function1) this.f90187d).invoke(in.swiggy.android.menucommons.generator.b.a(new in.swiggy.android.menucommons.generator.a((RestaurantEntity) this.b, (Map) this.f90186c), "swiggy://menu?restaurant_id=" + str + "&subSource=store-selector"));
                break;
        }
    }

    public Set r() {
        return Collections.unmodifiableSet(((LinkedHashMap) this.f90187d).keySet());
    }

    @Override // in.swiggy.android.dls.imageloading.b
    public void s(Drawable drawable) {
        if (((AtomicBoolean) this.b).get()) {
            androidx.compose.ui.graphics.painter.a aVar = (drawable.getIntrinsicWidth() <= 0 || drawable.getIntrinsicHeight() <= 0) ? null : new androidx.compose.ui.graphics.painter.a(new androidx.compose.ui.graphics.i(com.facebook.appevents.iap.t.S(drawable, 0, 0, 7)));
            if (aVar != null) {
                ((h1) this.f90186c).setValue(aVar);
            }
        }
    }

    public Typeface t() {
        Object obj = this.f90187d;
        obj.getClass();
        return (Typeface) obj;
    }

    @Override // in.swiggy.android.dls.imageloading.b
    public void u() {
        if (((AtomicBoolean) this.b).get()) {
            ((h1) this.f90186c).setValue((in.swiggy.android.compose.instamart.error.a) this.f90187d);
        }
    }

    @Override // com.swiggy.android.dw.schema.mutator.a
    public m1 v() {
        Function1 function1 = (Function1) this.f90187d;
        t0 t0Var = (t0) this.b;
        t0 t0Var2 = (t0) this.f90186c;
        if (t0Var2 == null) {
            List<com.swiggy.android.dw.schema.model.v2.n0> list = t0Var.f26114e;
            ArrayList arrayList = new ArrayList(b0.q(list, 10));
            for (com.swiggy.android.dw.schema.model.v2.n0 n0Var : list) {
                arrayList.add(new com.swiggy.android.dw.schema.model.v2.n0((m1) function1.invoke(n0Var.b), n0Var.f26073c));
            }
            return t0.d(t0Var, null, null, arrayList, 0, 0, 27);
        }
        k1 k1VarU = in.swiggy.android.widget.multisizemxn.item.n.u(t0Var.f26113d, t0Var2.f26113d, new t0(t0Var2.f26112c, null, 30).f26113d);
        int i2 = 1;
        int i3 = ((com.swiggy.android.dw.schema.properties.f) in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.B(new com.swiggy.android.dw.schema.properties.f(t0Var.f26116g), new com.swiggy.android.dw.schema.properties.f(t0Var2.f26116g), new com.swiggy.android.dw.schema.properties.f(i2))).f26159a;
        int i4 = ((h5) in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.B(new h5(t0Var.f26115f), new h5(t0Var2.f26115f), new h5(i2))).f26177a;
        List<com.swiggy.android.dw.schema.model.v2.n0> list2 = t0Var.f26114e;
        ArrayList arrayList2 = new ArrayList(b0.q(list2, 10));
        for (com.swiggy.android.dw.schema.model.v2.n0 n0Var2 : list2) {
            arrayList2.add(new com.swiggy.android.dw.schema.model.v2.n0((m1) function1.invoke(n0Var2.b), n0Var2.f26073c));
        }
        return t0.d(t0Var, null, k1VarU, arrayList2, i4, i3, 1);
    }

    public boolean x(CharSequence charSequence, int i2, int i3, androidx.emoji2.text.w wVar) {
        if ((wVar.f10603c & 3) == 0) {
            androidx.emoji2.text.d dVar = (androidx.emoji2.text.d) this.f90187d;
            androidx.emoji2.text.flatbuffer.a aVarB = wVar.b();
            int iA = aVarB.a(8);
            if (iA != 0) {
                aVarB.b.getShort(iA + aVarB.f10567a);
            }
            dVar.getClass();
            ThreadLocal threadLocal = androidx.emoji2.text.d.b;
            if (threadLocal.get() == null) {
                threadLocal.set(new StringBuilder());
            }
            StringBuilder sb = (StringBuilder) threadLocal.get();
            sb.setLength(0);
            while (i2 < i3) {
                sb.append(charSequence.charAt(i2));
                i2++;
            }
            TextPaint textPaint = dVar.f10563a;
            String string = sb.toString();
            int i4 = androidx.core.graphics.d.f9754a;
            boolean zHasGlyph = textPaint.hasGlyph(string);
            int i5 = wVar.f10603c & 4;
            wVar.f10603c = zHasGlyph ? i5 | 2 : i5 | 1;
        }
        return (wVar.f10603c & 3) == 2;
    }

    /* JADX WARN: Code duplicated, block: B:50:0x009d  */
    public void y(com.google.android.exoplayer2.upstream.j jVar, Uri uri, Map map, long j2, long j3, x0 x0Var) throws UnrecognizedInputFormatException {
        com.google.android.exoplayer2.extractor.j[] jVarArr;
        com.google.android.exoplayer2.extractor.g gVar = new com.google.android.exoplayer2.extractor.g(jVar, j2, j3);
        this.f90187d = gVar;
        if (((com.google.android.exoplayer2.extractor.j) this.f90186c) != null) {
            return;
        }
        synchronized (((com.google.android.exoplayer2.extractor.h) this.b)) {
            try {
                ArrayList arrayList = new ArrayList(14);
                List list = (List) map.get(com.newrelic.agent.android.util.Constants.Network.CONTENT_TYPE_HEADER);
                int iH = com.google.android.exoplayer2.util.b.h((list == null || list.isEmpty()) ? null : (String) list.get(0));
                if (iH != -1) {
                    com.google.android.exoplayer2.extractor.h.a(iH, arrayList);
                }
                int i2 = com.google.android.exoplayer2.util.b.i(uri);
                if (i2 != -1 && i2 != iH) {
                    com.google.android.exoplayer2.extractor.h.a(i2, arrayList);
                }
                int[] iArr = com.google.android.exoplayer2.extractor.h.f17295a;
                for (int i3 = 0; i3 < 14; i3++) {
                    int i4 = iArr[i3];
                    if (i4 != iH && i4 != i2) {
                        com.google.android.exoplayer2.extractor.h.a(i4, arrayList);
                    }
                }
                jVarArr = (com.google.android.exoplayer2.extractor.j[]) arrayList.toArray(new com.google.android.exoplayer2.extractor.j[arrayList.size()]);
            } catch (Throwable th) {
                throw th;
            }
        }
        boolean z = true;
        if (jVarArr.length == 1) {
            this.f90186c = jVarArr[0];
        } else {
            for (com.google.android.exoplayer2.extractor.j jVar2 : jVarArr) {
                try {
                    if (jVar2.c(gVar)) {
                        this.f90186c = jVar2;
                        gVar.f17293f = 0;
                        break;
                    }
                    boolean z2 = ((com.google.android.exoplayer2.extractor.j) this.f90186c) != null || gVar.f17291d == j2;
                    com.google.android.exoplayer2.util.c.i(z2);
                    gVar.f17293f = 0;
                } catch (EOFException unused) {
                    if (((com.google.android.exoplayer2.extractor.j) this.f90186c) != null || gVar.f17291d == j2) {
                    }
                } catch (Throwable th2) {
                    if (((com.google.android.exoplayer2.extractor.j) this.f90186c) == null && gVar.f17291d != j2) {
                        z = false;
                    }
                    com.google.android.exoplayer2.util.c.i(z);
                    gVar.f17293f = 0;
                    throw th2;
                }
                com.google.android.exoplayer2.util.c.i(z2);
                gVar.f17293f = 0;
            }
            if (((com.google.android.exoplayer2.extractor.j) this.f90186c) == null) {
                int i5 = com.google.android.exoplayer2.util.x.f19759a;
                StringBuilder sb = new StringBuilder();
                for (int i6 = 0; i6 < jVarArr.length; i6++) {
                    sb.append(jVarArr[i6].getClass().getSimpleName());
                    if (i6 < jVarArr.length - 1) {
                        sb.append(", ");
                    }
                }
                String string = sb.toString();
                StringBuilder sb2 = new StringBuilder(string.length() + 58);
                sb2.append("None of the available extractors (");
                sb2.append(string);
                sb2.append(") could read the stream.");
                throw new UnrecognizedInputFormatException(sb2.toString(), null, false, 1);
            }
        }
        ((com.google.android.exoplayer2.extractor.j) this.f90186c).d(x0Var);
    }

    public boolean z() {
        if (((y2) this.b).getValue() != this.f90187d) {
            return true;
        }
        e eVar = (e) this.f90186c;
        return eVar != null && eVar.z();
    }

    @Override // com.google.android.play.core.splitinstall.internal.n
    /* JADX INFO: renamed from: zza */
    public /* bridge */ /* synthetic */ Object mo238zza() {
        return new com.google.android.play.core.splitinstall.k(com.google.android.play.core.splitinstall.internal.m.a((n) this.b), com.google.android.play.core.splitinstall.internal.m.a((n) this.f90186c), com.google.android.play.core.splitinstall.internal.m.a((n) this.f90187d));
    }

    private final void B() {
    }

    @Override // com.bumptech.glide.load.resource.bitmap.u
    public void i() {
    }

    public /* synthetic */ e(Object obj, int i2) {
        this.f90185a = i2;
        this.b = obj;
    }

    public /* synthetic */ e(Object obj, Serializable serializable, Object obj2, int i2) {
        this.f90185a = i2;
        this.f90187d = obj;
        this.b = serializable;
        this.f90186c = obj2;
    }

    public e(Ref$ObjectRef ref$ObjectRef, in.swiggy.android.mxn.ads.c cVar, String str) {
        this.f90185a = 27;
        this.b = ref$ObjectRef;
        this.f90187d = cVar;
        this.f90186c = str;
    }

    public e(t0 t0Var, t0 t0Var2, Function1 function1) {
        this.f90185a = 16;
        t0Var.getClass();
        this.b = t0Var;
        this.f90186c = t0Var2;
        this.f90187d = function1;
    }

    public e(in.swiggy.android.nux.databinding.n nVar) {
        this.f90185a = 28;
        nVar.getClass();
        this.b = nVar;
    }

    public e(t tVar, com.moengage.core.internal.storage.database.g gVar, com.moengage.core.internal.storage.database.g gVar2) {
        this.f90185a = 15;
        tVar.getClass();
        gVar.getClass();
        gVar2.getClass();
        this.b = tVar;
        this.f90186c = gVar;
        this.f90187d = gVar2;
    }

    public e(String str, Class cls) {
        this.f90185a = 0;
        this.f90187d = new LinkedHashMap();
        this.f90186c = str;
        this.b = org.slf4j.d.c(e.class.getName() + "->" + cls.getSimpleName());
    }

    public e(String str) {
        this.f90185a = 9;
        n0 n0Var = new n0();
        n0Var.f18067k = str;
        this.b = new o0(n0Var);
    }

    public e(StreamConfigurationMap streamConfigurationMap, in.swiggy.android.web.intentChooser.a aVar) {
        this.f90185a = 1;
        this.f90187d = new HashMap();
        new HashMap();
        new HashMap();
        this.b = new e1(streamConfigurationMap);
        this.f90186c = aVar;
    }

    public e(Function1 function1) {
        this.f90185a = 6;
        this.b = function1;
        this.f90187d = new LinkedHashMap();
        this.f90186c = new LinkedHashMap();
    }

    public e(Context context) {
        this.f90185a = 7;
        this.b = context.getApplicationContext();
        this.f90186c = coil3.request.d.o;
        this.f90187d = new coil3.h();
    }

    public e(androidx.camera.core.impl.v vVar, androidx.camera.core.processing.d dVar) {
        this.f90185a = 2;
        this.f90186c = vVar;
        this.b = dVar;
    }

    public e(androidx.appcompat.view.f fVar, com.moengage.core.internal.utils.a aVar, androidx.emoji2.text.d dVar, Set set) {
        this.f90185a = 5;
        this.b = aVar;
        this.f90186c = fVar;
        this.f90187d = dVar;
        if (set.isEmpty()) {
            return;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            int[] iArr = (int[]) it.next();
            String str = new String(iArr, 0, iArr.length);
            D(str, 0, str.length(), 1, true, new q(str));
        }
    }

    public e(androidx.compose.ui.text.font.h0 h0Var, e eVar) {
        this.f90185a = 4;
        this.b = h0Var;
        this.f90186c = eVar;
        this.f90187d = h0Var.getValue();
    }

    public e(ParcelFileDescriptor parcelFileDescriptor, ArrayList arrayList, h hVar) {
        this.f90185a = 8;
        com.bumptech.glide.e.h(hVar, "Argument must not be null");
        this.b = hVar;
        com.bumptech.glide.e.h(arrayList, "Argument must not be null");
        this.f90186c = arrayList;
        this.f90187d = new com.bumptech.glide.load.data.i(parcelFileDescriptor);
    }

    public /* synthetic */ e(int i2, Object obj, Object obj2, Object obj3) {
        this.f90185a = i2;
        this.b = obj;
        this.f90186c = obj2;
        this.f90187d = obj3;
    }
}
