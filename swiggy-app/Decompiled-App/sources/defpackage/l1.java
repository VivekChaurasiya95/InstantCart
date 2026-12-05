package defpackage;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import com.bureau.backendconfig.BureauBackendConfig;
import com.bureau.backendconfig.models.Sa;
import com.bureau.base.b;
import com.bureau.devicefingerprint.models.devicedataholder.BApplicationInfo;
import com.bureau.devicefingerprint.models.devicedataholder.SelectAppInfo;
import com.bureau.devicefingerprint.tools.ExceptionSafeExecutorKt;
import com.google.android.gms.ads.y;
import io.michaelrocks.paranoid.Deobfuscator$devicefingerprint$Release;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.a0;
import kotlin.collections.z;

/* JADX INFO: loaded from: classes3.dex */
public final class l1 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final List f88768g = z.c(Deobfuscator$devicefingerprint$Release.getString(-37557044630915L));

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final List f88769h = a0.j(Deobfuscator$devicefingerprint$Release.getString(-37642943976835L), Deobfuscator$devicefingerprint$Release.getString(-37733138290051L), Deobfuscator$devicefingerprint$Release.getString(-37823332603267L), Deobfuscator$devicefingerprint$Release.getString(-37913526916483L), Deobfuscator$devicefingerprint$Release.getString(-38003721229699L), Deobfuscator$devicefingerprint$Release.getString(-38145455150467L), Deobfuscator$devicefingerprint$Release.getString(-38222764561795L), Deobfuscator$devicefingerprint$Release.getString(-38312958875011L), Deobfuscator$devicefingerprint$Release.getString(-38381678351747L), Deobfuscator$devicefingerprint$Release.getString(-38476167632259L), Deobfuscator$devicefingerprint$Release.getString(-38557772010883L), Deobfuscator$devicefingerprint$Release.getString(-38643671356803L), Deobfuscator$devicefingerprint$Release.getString(-38738160637315L), Deobfuscator$devicefingerprint$Release.getString(-38815470048643L), Deobfuscator$devicefingerprint$Release.getString(-38927139198339L), Deobfuscator$devicefingerprint$Release.getString(-39017333511555L), Deobfuscator$devicefingerprint$Release.getString(-39111822792067L), Deobfuscator$devicefingerprint$Release.getString(-39189132203395L), Deobfuscator$devicefingerprint$Release.getString(-39287916451203L), Deobfuscator$devicefingerprint$Release.getString(-39382405731715L), Deobfuscator$devicefingerprint$Release.getString(-39451125208451L), Deobfuscator$devicefingerprint$Release.getString(-39567089325443L), Deobfuscator$devicefingerprint$Release.getString(-39683053442435L), Deobfuscator$devicefingerprint$Release.getString(-39807607494019L), Deobfuscator$devicefingerprint$Release.getString(-39893506839939L), Deobfuscator$devicefingerprint$Release.getString(-40030945793411L), Deobfuscator$devicefingerprint$Release.getString(-40151204877699L), Deobfuscator$devicefingerprint$Release.getString(-40284348863875L), Deobfuscator$devicefingerprint$Release.getString(-40417492850051L), Deobfuscator$devicefingerprint$Release.getString(-40554931803523L), Deobfuscator$devicefingerprint$Release.getString(-40688075789699L), Deobfuscator$devicefingerprint$Release.getString(-40791155004803L), Deobfuscator$devicefingerprint$Release.getString(-40907119121795L), Deobfuscator$devicefingerprint$Release.getString(-41040263107971L), Deobfuscator$devicefingerprint$Release.getString(-41139047355779L), Deobfuscator$devicefingerprint$Release.getString(-41250716505475L), Deobfuscator$devicefingerprint$Release.getString(-41340910818691L), Deobfuscator$devicefingerprint$Release.getString(-41452579968387L), Deobfuscator$devicefingerprint$Release.getString(-41517004477827L), Deobfuscator$devicefingerprint$Release.getString(-41594313889155L), Deobfuscator$devicefingerprint$Release.getString(-41680213235075L));

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final List f88770i = a0.j(Deobfuscator$devicefingerprint$Release.getString(-41748932711811L), Deobfuscator$devicefingerprint$Release.getString(-41847716959619L), Deobfuscator$devicefingerprint$Release.getString(-41946501207427L), Deobfuscator$devicefingerprint$Release.getString(-42118299899267L), Deobfuscator$devicefingerprint$Release.getString(-42212789179779L), Deobfuscator$devicefingerprint$Release.getString(-42358818067843L), Deobfuscator$devicefingerprint$Release.getString(-42479077152131L), Deobfuscator$devicefingerprint$Release.getString(-42582156367235L), Deobfuscator$devicefingerprint$Release.getString(-42706710418819L), Deobfuscator$devicefingerprint$Release.getString(-42822674535811L), Deobfuscator$devicefingerprint$Release.getString(-42955818521987L), Deobfuscator$devicefingerprint$Release.getString(-43080372573571L), Deobfuscator$devicefingerprint$Release.getString(-43196336690563L), Deobfuscator$devicefingerprint$Release.getString(-43355250480515L), Deobfuscator$devicefingerprint$Release.getString(-43454034728323L), Deobfuscator$devicefingerprint$Release.getString(-43604358583683L), Deobfuscator$devicefingerprint$Release.getString(-43733207602563L), Deobfuscator$devicefingerprint$Release.getString(-43900711327107L));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f88771a;
    public final PackageManager b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f88772c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Lazy f88773d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final o.a0b1c2 f88774e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Lazy f88775f;

    public l1(Context context) {
        Deobfuscator$devicefingerprint$Release.getString(-37415310710147L);
        context.getClass();
        this.f88771a = context;
        PackageManager packageManager = context.getPackageManager();
        Deobfuscator$devicefingerprint$Release.getString(-37449670448515L);
        packageManager.getClass();
        this.b = packageManager;
        Sa sa = BureauBackendConfig.INSTANCE.getBackendConfig().getFeatureFlags().getSa();
        this.f88772c = sa.getEnabled() ? sa.get_m().getC() : EmptyList.f87280a;
        this.f88773d = LazyKt.lazy(new o.LPT9(this));
        this.f88774e = o.a0b1c2.b;
        this.f88775f = LazyKt.lazy(new o.key(this));
    }

    public final List a() {
        EmptyList emptyList = EmptyList.f87280a;
        try {
            Set setI0 = CollectionsKt.I0(CollectionsKt.j0(this.f88772c, CollectionsKt.j0(f88770i, f88769h)));
            List list = (List) this.f88775f.getF87262a();
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                String packageName_ = ((BApplicationInfo) obj).getPackageName_();
                if (!(packageName_ != null ? setI0.contains(packageName_) : false)) {
                    arrayList.add(obj);
                }
            }
            return arrayList;
        } catch (Throwable th) {
            ExceptionSafeExecutorKt.logError(th);
            return emptyList;
        }
    }

    public final List b() {
        PackageManager packageManager = this.b;
        EmptyList emptyList = EmptyList.f87280a;
        try {
            ArrayList arrayList = new ArrayList();
            for (String str : f88768g) {
                if (b.a(packageManager, str)) {
                    PackageInfo packageInfo = packageManager.getPackageInfo(str, 0);
                    long jLastModified = -1;
                    long j2 = packageInfo != null ? packageInfo.firstInstallTime : -1L;
                    long j3 = packageInfo != null ? packageInfo.lastUpdateTime : -1L;
                    List listG = y.g("stat /storage/self/primary/Android/data/" + str);
                    try {
                        jLastModified = new File("/storage/self/primary/Android/data/" + str).lastModified();
                    } catch (Throwable th) {
                        ExceptionSafeExecutorKt.logError(th);
                    }
                    arrayList.add(new SelectAppInfo(str, j2, j3, jLastModified, listG));
                }
            }
            return arrayList;
        } catch (Throwable th2) {
            ExceptionSafeExecutorKt.logError(th2);
            return emptyList;
        }
    }

    public final List c() {
        EmptyList emptyList = EmptyList.f87280a;
        try {
            List list = (List) this.f88775f.getF87262a();
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String packageName_ = ((BApplicationInfo) it.next()).getPackageName_();
                if (packageName_ != null) {
                    arrayList.add(packageName_);
                }
            }
            Set setI0 = CollectionsKt.I0(arrayList);
            ArrayList arrayListJ0 = CollectionsKt.j0(this.f88772c, CollectionsKt.j0(f88770i, f88769h));
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayListJ0) {
                if (!setI0.contains((String) obj)) {
                    arrayList2.add(obj);
                }
            }
            return arrayList2;
        } catch (Throwable th) {
            ExceptionSafeExecutorKt.logError(th);
            return emptyList;
        }
    }
}
