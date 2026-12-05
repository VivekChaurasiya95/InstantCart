package androidx.browser.customtabs;

import android.animation.ValueAnimator;
import android.app.ActivityOptions;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.animation.DecelerateInterpolator;
import android.widget.TextView;
import androidx.camera.camera2.internal.f2;
import androidx.databinding.DataBinderMapperImpl;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableFloat;
import androidx.databinding.z;
import androidx.recyclerview.widget.v0;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.exoplayer2.upstream.cache.h;
import com.google.android.exoplayer2.upstream.cache.j;
import com.google.android.exoplayer2.upstream.cache.k;
import com.google.android.exoplayer2.upstream.cache.l;
import com.google.android.exoplayer2.upstream.cache.o;
import com.google.android.exoplayer2.util.x;
import com.google.android.gms.common.internal.c0;
import com.google.android.gms.internal.gtm.zzbx;
import com.google.android.material.tabs.TabLayout;
import com.moengage.richnotification.internal.models.i;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.compose.screen.host.MenuRoute;
import in.swiggy.android.dash.timeline.list.viewModel.component.n;
import in.swiggy.android.dogallery.f;
import in.swiggy.android.dogallery.ui.DineoutGalleryFragment;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.detail.model.MediaCardData;
import java.io.BufferedInputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes3.dex */
public class d implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f895a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f896c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f897d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f898e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f899f;

    public d(int i2) {
        this.f895a = i2;
        switch (i2) {
            case 11:
                this.f898e = new DecelerateInterpolator();
                this.f899f = new ObservableFloat(1.0f);
                break;
            default:
                this.f896c = new Intent("android.intent.action.VIEW");
                this.f897d = new com.moengage.core.internal.utils.a(1);
                this.b = true;
                break;
        }
    }

    public static int j(h hVar, int i2) {
        int iHashCode = hVar.b.hashCode() + (hVar.f19530a * 31);
        l lVar = hVar.f19533e;
        if (i2 < 2) {
            long jA = k.a(lVar);
            return (iHashCode * 31) + ((int) (jA ^ (jA >>> 32)));
        }
        return lVar.hashCode() + (iHashCode * 31);
    }

    public static h l(int i2, DataInputStream dataInputStream) throws IOException {
        l lVarN;
        int i3 = dataInputStream.readInt();
        String utf = dataInputStream.readUTF();
        if (i2 < 2) {
            long j2 = dataInputStream.readLong();
            com.google.android.exoplayer2.upstream.cache.d dVar = new com.google.android.exoplayer2.upstream.cache.d();
            dVar.a(Long.valueOf(j2), "exo_len");
            lVarN = l.f19538c.b(dVar);
        } else {
            lVarN = f2.n(dataInputStream);
        }
        return new h(i3, utf, lVarN);
    }

    @Override // com.google.android.exoplayer2.upstream.cache.j
    public void a(h hVar, boolean z) {
        this.b = true;
    }

    @Override // com.google.android.exoplayer2.upstream.cache.j
    public boolean b() {
        in.swiggy.android.widget.compact.item.v2.compose.factory.j jVar = (in.swiggy.android.widget.compact.item.v2.compose.factory.j) this.f898e;
        return ((File) jVar.b).exists() || ((File) jVar.f69783c).exists();
    }

    @Override // com.google.android.exoplayer2.upstream.cache.j
    public void c(HashMap map) throws Throwable {
        if (this.b) {
            e(map);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.cache.j
    public void delete() {
        in.swiggy.android.widget.compact.item.v2.compose.factory.j jVar = (in.swiggy.android.widget.compact.item.v2.compose.factory.j) this.f898e;
        ((File) jVar.b).delete();
        ((File) jVar.f69783c).delete();
    }

    @Override // com.google.android.exoplayer2.upstream.cache.j
    public void e(HashMap map) throws Throwable {
        in.swiggy.android.widget.compact.item.v2.compose.factory.j jVar = (in.swiggy.android.widget.compact.item.v2.compose.factory.j) this.f898e;
        DataOutputStream dataOutputStream = null;
        try {
            com.google.android.exoplayer2.util.a aVarF = jVar.F();
            o oVar = (o) this.f899f;
            if (oVar == null) {
                this.f899f = new o(aVarF);
            } else {
                oVar.a(aVarF);
            }
            DataOutputStream dataOutputStream2 = new DataOutputStream((o) this.f899f);
            try {
                dataOutputStream2.writeInt(2);
                dataOutputStream2.writeInt(0);
                dataOutputStream2.writeInt(map.size());
                int iJ = 0;
                for (h hVar : map.values()) {
                    dataOutputStream2.writeInt(hVar.f19530a);
                    dataOutputStream2.writeUTF(hVar.b);
                    f2.p(hVar.f19533e, dataOutputStream2);
                    iJ += j(hVar, 2);
                }
                dataOutputStream2.writeInt(iJ);
                dataOutputStream2.close();
                ((File) jVar.f69783c).delete();
                int i2 = x.f19759a;
                this.b = false;
            } catch (Throwable th) {
                th = th;
                dataOutputStream = dataOutputStream2;
                x.g(dataOutputStream);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    @Override // com.google.android.exoplayer2.upstream.cache.j
    public void f(h hVar) {
        this.b = true;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0058  */
    @Override // com.google.android.exoplayer2.upstream.cache.j
    public void g(HashMap map, SparseArray sparseArray) throws Throwable {
        DataInputStream dataInputStream;
        com.google.android.exoplayer2.util.c.i(!this.b);
        Cipher cipher = (Cipher) this.f896c;
        in.swiggy.android.widget.compact.item.v2.compose.factory.j jVar = (in.swiggy.android.widget.compact.item.v2.compose.factory.j) this.f898e;
        File file = (File) jVar.b;
        File file2 = (File) jVar.b;
        File file3 = (File) jVar.f69783c;
        if (file.exists() || file3.exists()) {
            DataInputStream dataInputStream2 = null;
            try {
                if (file3.exists()) {
                    file2.delete();
                    file3.renameTo(file2);
                }
                BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file2));
                DataInputStream dataInputStream3 = new DataInputStream(bufferedInputStream);
                try {
                    int i2 = dataInputStream3.readInt();
                    if (i2 < 0 || i2 > 2) {
                        x.g(dataInputStream3);
                    } else {
                        if ((dataInputStream3.readInt() & 1) == 0) {
                            dataInputStream = dataInputStream3;
                        } else if (cipher == null) {
                            x.g(dataInputStream3);
                        } else {
                            byte[] bArr = new byte[16];
                            dataInputStream3.readFully(bArr);
                            IvParameterSpec ivParameterSpec = new IvParameterSpec(bArr);
                            try {
                                SecretKeySpec secretKeySpec = (SecretKeySpec) this.f897d;
                                int i3 = x.f19759a;
                                cipher.init(2, secretKeySpec, ivParameterSpec);
                                dataInputStream = new DataInputStream(new CipherInputStream(bufferedInputStream, cipher));
                            } catch (InvalidAlgorithmParameterException e2) {
                                e = e2;
                                throw new IllegalStateException(e);
                            } catch (InvalidKeyException e3) {
                                e = e3;
                                throw new IllegalStateException(e);
                            }
                        }
                        try {
                            int i4 = dataInputStream.readInt();
                            int iJ = 0;
                            for (int i5 = 0; i5 < i4; i5++) {
                                h hVarL = l(i2, dataInputStream);
                                String str = hVarL.b;
                                map.put(str, hVarL);
                                sparseArray.put(hVarL.f19530a, str);
                                iJ += j(hVarL, i2);
                            }
                            int i6 = dataInputStream.readInt();
                            boolean z = dataInputStream.read() == -1;
                            if (i6 == iJ && z) {
                                x.g(dataInputStream);
                                return;
                            }
                            x.g(dataInputStream);
                        } catch (IOException unused) {
                            dataInputStream2 = dataInputStream;
                            if (dataInputStream2 != null) {
                                x.g(dataInputStream2);
                            }
                        } catch (Throwable th) {
                            dataInputStream2 = dataInputStream;
                            th = th;
                            if (dataInputStream2 != null) {
                                x.g(dataInputStream2);
                            }
                            throw th;
                        }
                    }
                } catch (IOException unused2) {
                    dataInputStream2 = dataInputStream3;
                } catch (Throwable th2) {
                    th = th2;
                    dataInputStream2 = dataInputStream3;
                }
            } catch (IOException unused3) {
            } catch (Throwable th3) {
                th = th3;
            }
            map.clear();
            sparseArray.clear();
            file2.delete();
            file3.delete();
        }
    }

    public e h() {
        Intent intent = (Intent) this.f896c;
        if (!intent.hasExtra("android.support.customtabs.extra.SESSION")) {
            Bundle bundle = new Bundle();
            bundle.putBinder("android.support.customtabs.extra.SESSION", null);
            intent.putExtras(bundle);
        }
        intent.putExtra("android.support.customtabs.extra.EXTRA_ENABLE_INSTANT_APPS", this.b);
        ((com.moengage.core.internal.utils.a) this.f897d).getClass();
        intent.putExtras(new Bundle());
        Bundle bundle2 = (Bundle) this.f899f;
        if (bundle2 != null) {
            intent.putExtras(bundle2);
        }
        intent.putExtra("androidx.browser.customtabs.extra.SHARE_STATE", 0);
        String strA = b.a();
        if (!TextUtils.isEmpty(strA)) {
            Bundle bundleExtra = intent.hasExtra("com.android.browser.headers") ? intent.getBundleExtra("com.android.browser.headers") : new Bundle();
            if (!bundleExtra.containsKey("Accept-Language")) {
                bundleExtra.putString("Accept-Language", strA);
                intent.putExtra("com.android.browser.headers", bundleExtra);
            }
        }
        if (Build.VERSION.SDK_INT >= 34) {
            if (((ActivityOptions) this.f898e) == null) {
                this.f898e = a.a();
            }
            c.a((ActivityOptions) this.f898e, false);
        }
        ActivityOptions activityOptions = (ActivityOptions) this.f898e;
        return new e(intent, activityOptions != null ? activityOptions.toBundle() : null);
    }

    public void i() {
        ValueAnimator valueAnimator = (ValueAnimator) this.f896c;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimator2 = (ValueAnimator) this.f897d;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        this.f896c = null;
        this.f897d = null;
        this.b = false;
    }

    public void k() {
        MediaCardData mediaCardData;
        TabLayout tabLayout = (TabLayout) this.f896c;
        tabLayout.j();
        v0 v0Var = (v0) this.f899f;
        if (v0Var != null) {
            int iE = v0Var.e();
            for (int i2 = 0; i2 < iE; i2++) {
                com.google.android.material.tabs.h hVarH = tabLayout.h();
                DineoutGalleryFragment dineoutGalleryFragment = (DineoutGalleryFragment) ((n) this.f898e).b;
                int i3 = DineoutGalleryFragment.c1;
                LayoutInflater layoutInflaterFrom = LayoutInflater.from(dineoutGalleryFragment.getContext());
                int i4 = in.swiggy.android.dogallery.databinding.j.x;
                DataBinderMapperImpl dataBinderMapperImpl = androidx.databinding.h.f10124a;
                String title = null;
                in.swiggy.android.dogallery.databinding.j jVar = (in.swiggy.android.dogallery.databinding.j) z.s(layoutInflaterFrom, f.item_gallery_tab_view, null, false, null);
                jVar.getClass();
                TextView textView = jVar.w;
                List list = (List) ((in.swiggy.android.dogallery.viewmodel.c) dineoutGalleryFragment.u1()).x.getValue();
                if (list != null && (mediaCardData = (MediaCardData) CollectionsKt.W(i2, list)) != null) {
                    title = mediaCardData.getTitle();
                }
                textView.setText(title);
                hVarH.b = jVar.f10142e;
                com.google.android.material.tabs.k kVar = hVarH.f22453d;
                if (kVar != null) {
                    kVar.d();
                }
                tabLayout.b(hVarH, false);
            }
            if (iE > 0) {
                int iMin = Math.min(((ViewPager2) this.f897d).getCurrentItem(), tabLayout.getTabCount() - 1);
                if (iMin != tabLayout.getSelectedTabPosition()) {
                    tabLayout.n(tabLayout.g(iMin));
                }
            }
        }
    }

    public synchronized void m() {
        try {
            if (this.b) {
                return;
            }
            this.b = true;
            Context context = (Context) this.f899f;
            if (context != null) {
                ((coil3.util.a) this.f897d).b(context);
                context.unregisterComponentCallbacks((coil3.util.b) this.f898e);
            }
            ((WeakReference) this.f896c).clear();
        } catch (Throwable th) {
            throw th;
        }
    }

    public String toString() {
        switch (this.f895a) {
            case 7:
                StringBuilder sb = new StringBuilder("ExpandedTemplate(type='");
                sb.append((String) this.f896c);
                sb.append("', layoutStyle=");
                sb.append((i) this.f897d);
                sb.append(", actionButtonList=");
                sb.append((List) this.f898e);
                sb.append(", cards=");
                sb.append((List) this.f899f);
                sb.append(", autoStart=");
                return androidx.camera.camera2.internal.l.x(sb, this.b, ')');
            default:
                return super.toString();
        }
    }

    @Override // com.google.android.exoplayer2.upstream.cache.j
    public void d(long j2) {
    }

    public d(boolean z, Integer num, Integer num2, Integer num3, Integer num4) {
        this.f895a = 3;
        this.b = z;
        this.f896c = num;
        this.f897d = num2;
        this.f898e = num3;
        this.f899f = num4;
    }

    public d(d0 d0Var, Function0 function0) {
        this.f895a = 8;
        d0Var.getClass();
        this.f896c = d0Var;
        this.f897d = function0;
    }

    public d(MenuRoute menuRoute, in.swiggy.android.apputils.usecase.a aVar, in.swiggy.android.analytics.interfaces.a aVar2, IFeatureFlags iFeatureFlags) {
        this.f895a = 9;
        menuRoute.getClass();
        aVar2.getClass();
        iFeatureFlags.getClass();
        this.f896c = menuRoute;
        this.f897d = aVar;
        this.f898e = aVar2;
        this.f899f = iFeatureFlags;
    }

    public d(String str, i iVar, List list, List list2, boolean z) {
        this.f895a = 7;
        str.getClass();
        list.getClass();
        list2.getClass();
        this.f896c = str;
        this.f897d = iVar;
        this.f898e = list;
        this.f899f = list2;
        this.b = z;
    }

    public d(coil3.o oVar) {
        this.f895a = 2;
        this.f896c = new WeakReference(oVar);
        this.f897d = new coil3.util.a(this, oVar);
        this.f898e = new coil3.util.b(this);
    }

    public d(TabLayout tabLayout, ViewPager2 viewPager2, n nVar) {
        this.f895a = 6;
        this.f896c = tabLayout;
        this.f897d = viewPager2;
        this.f898e = nVar;
    }

    public d(ObservableBoolean observableBoolean, in.swiggy.android.dls.span.d dVar, Function0 function0) {
        this.f895a = 10;
        observableBoolean.getClass();
        this.f896c = observableBoolean;
        this.f897d = dVar;
        this.f898e = function0;
        this.f899f = new androidx.databinding.b(this, 15);
    }

    public d(boolean z, Function0 function0) {
        this.f895a = 1;
        this.b = z;
        this.f896c = function0;
        this.f897d = androidx.compose.animation.core.c.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        this.f898e = new ArrayList();
    }

    public d(File file) {
        this.f895a = 4;
        this.f896c = null;
        this.f897d = null;
        this.f898e = new in.swiggy.android.widget.compact.item.v2.compose.factory.j(file);
    }

    public d(zzbx zzbxVar) {
        this.f895a = 5;
        com.google.android.gms.analytics.n nVarZzd = zzbxVar.zzd();
        com.google.android.gms.common.util.b bVarZzr = zzbxVar.zzr();
        c0.i(nVarZzd);
        this.f896c = nVarZzd;
        this.f898e = new ArrayList();
        com.google.android.gms.analytics.i iVar = new com.google.android.gms.analytics.i(this, bVarZzr);
        iVar.f20304f = true;
        this.f897d = iVar;
        this.f899f = zzbxVar;
    }
}
