package androidx.appcompat.app;

import android.R;
import android.content.res.Resources;
import android.graphics.Region;
import android.os.Build;
import android.os.IInterface;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import androidx.appcompat.widget.h1;
import androidx.camera.camera2.internal.u1;
import androidx.profileinstaller.ProfileInstallReceiver;
import androidx.recyclerview.widget.d1;
import androidx.recyclerview.widget.e1;
import androidx.recyclerview.widget.j2;
import androidx.viewpager2.widget.ViewPager2;
import androidx.work.impl.WorkDatabase;
import androidx.work.multiprocess.parcelable.ParcelableWorkRequests;
import com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser$Reader$EndOfFileException;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* JADX INFO: loaded from: classes.dex */
public class w implements h1, androidx.profileinstaller.c, j2, androidx.core.view.accessibility.p, androidx.work.multiprocess.l, com.bumptech.glide.b, com.bumptech.glide.util.pool.a, com.bumptech.glide.load.resource.bitmap.j, com.bumptech.glide.load.e, com.bumptech.glide.load.resource.transcode.a, OnCompleteListener, com.google.android.gms.tasks.f, com.google.android.gms.tasks.g, com.google.android.play.core.appupdate.internal.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f330a;

    public w(int i2) {
        Object obj = null;
        switch (i2) {
            case 4:
                this.f330a = new androidx.collection.u(obj);
                break;
            case 5:
                this.f330a = new Region();
                break;
            case 6:
                this.f330a = Build.VERSION.SDK_INT >= 28 ? new androidx.compose.ui.text.font.a0() : new in.swiggy.android.commonsui.ui.fragment.e(7);
                break;
            case 9:
                this.f330a = kotlinx.coroutines.flow.i.a(androidx.datastore.core.x.b);
                break;
            case 13:
                this.f330a = null;
                break;
            case 22:
                this.f330a = ByteBuffer.allocate(4);
                break;
            case 24:
                this.f330a = new ArrayList();
                break;
            default:
                this.f330a = new androidx.compose.runtime.collection.c(new androidx.compose.foundation.gestures.f[16]);
                break;
        }
    }

    @Override // androidx.work.multiprocess.l
    public void a(IInterface iInterface, androidx.work.multiprocess.m mVar) {
        ((androidx.work.multiprocess.e) iInterface).f(com.facebook.appevents.cloudbridge.c.L(new ParcelableWorkRequests((List) this.f330a)), mVar);
    }

    @Override // com.bumptech.glide.util.pool.a
    public Object b() {
        androidx.emoji.text.i iVar = (androidx.emoji.text.i) this.f330a;
        return new com.bumptech.glide.load.engine.v((com.bumptech.glide.load.engine.executor.e) iVar.f10546a, (com.bumptech.glide.load.engine.executor.e) iVar.b, (com.bumptech.glide.load.engine.executor.e) iVar.f10547c, (com.bumptech.glide.load.engine.executor.e) iVar.f10548d, (com.bumptech.glide.load.engine.q) iVar.f10549e, (com.bumptech.glide.load.engine.q) iVar.f10550f, (androidx.work.impl.model.z) iVar.f10551g);
    }

    @Override // com.bumptech.glide.b
    public com.bumptech.glide.request.g build() {
        com.bumptech.glide.request.g gVar = (com.bumptech.glide.request.g) this.f330a;
        return gVar != null ? gVar : new com.bumptech.glide.request.g();
    }

    @Override // androidx.recyclerview.widget.j2
    public int c(View view) {
        return d1.L(view) - ((ViewGroup.MarginLayoutParams) ((e1) view.getLayoutParams())).leftMargin;
    }

    @Override // com.bumptech.glide.load.e
    public void d(byte[] bArr, Object obj, MessageDigest messageDigest) {
        Integer num = (Integer) obj;
        if (num == null) {
            return;
        }
        messageDigest.update(bArr);
        synchronized (((ByteBuffer) this.f330a)) {
            ((ByteBuffer) this.f330a).position(0);
            messageDigest.update(((ByteBuffer) this.f330a).putInt(num.intValue()).array());
        }
    }

    @Override // androidx.recyclerview.widget.j2
    public int e() {
        return ((d1) this.f330a).getPaddingLeft();
    }

    @Override // androidx.profileinstaller.c
    public void f() {
        Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
    }

    @Override // androidx.profileinstaller.c
    public void g(int i2, Object obj) {
        String str;
        switch (i2) {
            case 1:
                str = "RESULT_INSTALL_SUCCESS";
                break;
            case 2:
                str = "RESULT_ALREADY_INSTALLED";
                break;
            case 3:
                str = "RESULT_UNSUPPORTED_ART_VERSION";
                break;
            case 4:
                str = "RESULT_NOT_WRITABLE";
                break;
            case 5:
                str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                break;
            case 6:
                str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                break;
            case 7:
                str = "RESULT_IO_EXCEPTION";
                break;
            case 8:
                str = "RESULT_PARSE_EXCEPTION";
                break;
            case 9:
            default:
                str = "";
                break;
            case 10:
                str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                break;
            case 11:
                str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                break;
        }
        if (i2 == 6 || i2 == 7 || i2 == 8) {
            Log.e("ProfileInstaller", str, (Throwable) obj);
        } else {
            Log.d("ProfileInstaller", str);
        }
        ((ProfileInstallReceiver) this.f330a).setResultCode(i2);
    }

    @Override // com.bumptech.glide.load.resource.transcode.a
    public com.bumptech.glide.load.engine.c0 h(com.bumptech.glide.load.engine.c0 c0Var, com.bumptech.glide.load.g gVar) {
        Resources resources = (Resources) this.f330a;
        if (c0Var == null) {
            return null;
        }
        return new com.bumptech.glide.load.resource.bitmap.d(resources, c0Var);
    }

    @Override // com.bumptech.glide.load.resource.bitmap.j
    public int i() {
        return q() | (q() << 8);
    }

    @Override // androidx.recyclerview.widget.j2
    public int j() {
        d1 d1Var = (d1) this.f330a;
        return d1Var.n - d1Var.getPaddingRight();
    }

    @Override // androidx.recyclerview.widget.j2
    public View k(int i2) {
        return ((d1) this.f330a).G(i2);
    }

    @Override // androidx.recyclerview.widget.j2
    public int l(View view) {
        return d1.O(view) + ((ViewGroup.MarginLayoutParams) ((e1) view.getLayoutParams())).rightMargin;
    }

    @Override // com.bumptech.glide.load.resource.bitmap.j
    public int m(int i2, byte[] bArr) throws DefaultImageHeaderParser$Reader$EndOfFileException {
        int i3 = 0;
        int i4 = 0;
        while (i3 < i2 && (i4 = ((InputStream) this.f330a).read(bArr, i3, i2 - i3)) != -1) {
            i3 += i4;
        }
        if (i3 == 0 && i4 == -1) {
            throw new DefaultImageHeaderParser$Reader$EndOfFileException();
        }
        return i3;
    }

    public void n(CancellationException cancellationException) {
        androidx.compose.runtime.collection.c cVar = (androidx.compose.runtime.collection.c) this.f330a;
        int i2 = cVar.f6311c;
        kotlinx.coroutines.l[] lVarArr = new kotlinx.coroutines.l[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            lVarArr[i3] = ((androidx.compose.foundation.gestures.f) cVar.f6310a[i3]).b;
        }
        for (int i4 = 0; i4 < i2; i4++) {
            lVarArr[i4].b(cancellationException);
        }
        if (cVar.f6311c == 0) {
            return;
        }
        androidx.compose.foundation.internal.a.c("uncancelled requests present");
    }

    public void o() {
        ((androidx.compose.runtime.q) this.f330a).getClass();
    }

    @Override // com.google.android.gms.tasks.g
    public void onCanceled() {
        ((com.google.android.gms.tasks.i) this.f330a).f21802a.x();
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public void onComplete(Task task) {
        ((CountDownLatch) this.f330a).countDown();
    }

    @Override // com.google.android.gms.tasks.f
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        ((com.google.android.gms.tasks.g) this.f330a).onCanceled();
    }

    @Override // androidx.core.view.accessibility.p
    public boolean p(View view) {
        androidx.work.impl.model.o oVar = (androidx.work.impl.model.o) this.f330a;
        int currentItem = ((ViewPager2) view).getCurrentItem() - 1;
        ViewPager2 viewPager2 = (ViewPager2) oVar.f12639e;
        if (viewPager2.r) {
            viewPager2.j(currentItem, true);
        }
        return true;
    }

    @Override // com.bumptech.glide.load.resource.bitmap.j
    public short q() throws IOException {
        int i2 = ((InputStream) this.f330a).read();
        if (i2 != -1) {
            return (short) i2;
        }
        throw new DefaultImageHeaderParser$Reader$EndOfFileException();
    }

    public androidx.datastore.core.u r() {
        return (androidx.datastore.core.u) ((kotlinx.coroutines.flow.q0) this.f330a).getValue();
    }

    public void s() {
        View view = (View) this.f330a;
        if (view != null) {
            ((InputMethodManager) view.getContext().getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    @Override // com.bumptech.glide.load.resource.bitmap.j
    public long skip(long j2) throws IOException {
        InputStream inputStream = (InputStream) this.f330a;
        if (j2 < 0) {
            return 0L;
        }
        long j3 = j2;
        while (j3 > 0) {
            long jSkip = inputStream.skip(j3);
            if (jSkip <= 0) {
                if (inputStream.read() == -1) {
                    break;
                }
                jSkip = 1;
            }
            j3 -= jSkip;
        }
        return j2 - j3;
    }

    public u1 t(in.swiggy.android.mndutils.n nVar, androidx.compose.ui.platform.u uVar) {
        long jC;
        boolean zA;
        long jG;
        androidx.collection.u uVar2 = (androidx.collection.u) this.f330a;
        androidx.collection.u uVar3 = new androidx.collection.u(nVar.r().size());
        List listR = nVar.r();
        int size = listR.size();
        for (int i2 = 0; i2 < size; i2++) {
            androidx.compose.ui.input.pointer.s sVar = (androidx.compose.ui.input.pointer.s) listR.get(i2);
            androidx.compose.ui.input.pointer.r rVar = (androidx.compose.ui.input.pointer.r) uVar2.b(sVar.c());
            if (rVar == null) {
                zA = false;
                jC = sVar.l();
                jG = sVar.f();
            } else {
                jC = rVar.c();
                zA = rVar.a();
                jG = uVar.G(rVar.b());
            }
            uVar3.f(sVar.c(), new androidx.compose.ui.input.pointer.q(sVar.c(), sVar.l(), sVar.f(), sVar.a(), sVar.h(), jC, jG, zA, sVar.k(), sVar.b(), sVar.j(), sVar.i(), sVar.e(), sVar.d()));
            if (sVar.a()) {
                uVar2.f(sVar.c(), new androidx.compose.ui.input.pointer.r(sVar.l(), sVar.g(), sVar.a()));
            } else {
                uVar2.g(sVar.c());
            }
        }
        return new u1(uVar3, nVar);
    }

    public void u() {
        androidx.compose.runtime.collection.c cVar = (androidx.compose.runtime.collection.c) this.f330a;
        IntRange intRangeK = kotlin.ranges.r.k(0, cVar.f6311c);
        int i2 = intRangeK.f87487a;
        int i3 = intRangeK.b;
        if (i2 <= i3) {
            while (true) {
                kotlinx.coroutines.m mVar = ((androidx.compose.foundation.gestures.f) cVar.f6310a[i2]).b;
                Unit unit = Unit.f87273a;
                kotlin.k kVar = Result.b;
                mVar.resumeWith(unit);
                if (i2 == i3) {
                    break;
                } else {
                    i2++;
                }
            }
        }
        cVar.g();
    }

    public void v(androidx.compose.ui.unit.l lVar) {
        ((Region) this.f330a).set(lVar.f8734a, lVar.b, lVar.f8735c, lVar.f8736d);
    }

    public void w() {
        View viewFindViewById;
        View view = (View) this.f330a;
        if (view == null) {
            return;
        }
        if (view.isInEditMode() || view.onCheckIsTextEditor()) {
            view.requestFocus();
            viewFindViewById = view;
        } else {
            viewFindViewById = view.getRootView().findFocus();
        }
        if (viewFindViewById == null) {
            viewFindViewById = view.getRootView().findViewById(R.id.content);
        }
        if (viewFindViewById == null || !viewFindViewById.hasWindowFocus()) {
            return;
        }
        viewFindViewById.post(new defpackage.i(viewFindViewById, 3));
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0027  */
    public void x(androidx.datastore.core.u uVar) {
        Object value;
        androidx.datastore.core.u uVar2;
        uVar.getClass();
        kotlinx.coroutines.flow.q0 q0Var = (kotlinx.coroutines.flow.q0) this.f330a;
        do {
            value = q0Var.getValue();
            uVar2 = (androidx.datastore.core.u) value;
            if (uVar2 instanceof androidx.datastore.core.r ? true : Intrinsics.e(uVar2, androidx.datastore.core.x.b)) {
                uVar2 = uVar;
            } else if (uVar2 instanceof androidx.datastore.core.d) {
                if (uVar.f10365a > uVar2.f10365a) {
                    uVar2 = uVar;
                }
            } else if (!(uVar2 instanceof androidx.datastore.core.p)) {
                androidx.work.impl.model.p.j();
                return;
            }
        } while (!q0Var.j(value, uVar2));
    }

    @Override // com.google.android.play.core.appupdate.internal.c
    public Object zza() {
        com.google.android.play.core.appupdate.e eVar = (com.google.android.play.core.appupdate.e) ((com.google.android.play.core.appupdate.internal.c) this.f330a).zza();
        if (eVar != null) {
            return eVar;
        }
        com.google.gson.internal.c.s("Cannot return null from a non-@Nullable @Provides method");
        return null;
    }

    public w(WorkDatabase workDatabase) {
        workDatabase.getClass();
        this.f330a = workDatabase;
    }

    public /* synthetic */ w(Object obj) {
        this.f330a = obj;
    }
}
