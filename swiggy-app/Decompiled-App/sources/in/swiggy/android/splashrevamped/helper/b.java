package in.swiggy.android.splashrevamped.helper;

import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.request.target.i;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.splashrevamped.fragment.SplashLocationFragmentRevamped;
import kotlin.Result;
import kotlin.jvm.functions.Function0;
import kotlin.k;
import kotlinx.coroutines.m;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements com.bumptech.glide.request.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f64631a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f64632c;

    public /* synthetic */ b(int i2, Object obj, Object obj2) {
        this.f64631a = i2;
        this.b = obj;
        this.f64632c = obj2;
    }

    @Override // com.bumptech.glide.request.f
    public final boolean i(GlideException glideException, Object obj, i iVar, boolean z) {
        String name;
        int i2 = this.f64631a;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                iVar.getClass();
                if (glideException != null) {
                    if (b.class.isAnonymousClass()) {
                        name = b.class.getName();
                        if (name.length() > 23) {
                            name = name.substring(name.length() - 23, name.length());
                        }
                    } else {
                        name = b.class.getSimpleName();
                        if (name.length() > 23) {
                            name = name.substring(0, 23);
                        }
                    }
                    w.l(name, glideException);
                }
                ((c) obj2).b();
                return true;
            case 1:
                m mVar = (m) obj2;
                if (mVar.x()) {
                    k kVar = Result.b;
                    mVar.resumeWith(new in.swiggy.android.clusterwidget.masthead.f(false, ((in.swiggy.android.mndutils.datamodel.e) this.f64632c).f57119a));
                }
                return false;
            default:
                obj.getClass();
                iVar.getClass();
                ((Function0) obj2).invoke();
                return false;
        }
    }

    @Override // com.bumptech.glide.request.f
    public final boolean k(Object obj, Object obj2, i iVar, DataSource dataSource, boolean z) {
        int i2 = this.f64631a;
        Object obj3 = this.f64632c;
        switch (i2) {
            case 0:
                obj2.getClass();
                dataSource.getClass();
                SplashLocationFragmentRevamped splashLocationFragmentRevamped = (SplashLocationFragmentRevamped) obj3;
                ((in.swiggy.android.splashrevamped.viewmodel.a) splashLocationFragmentRevamped.u1()).O = true;
                ((in.swiggy.android.splashrevamped.viewmodel.a) splashLocationFragmentRevamped.u1()).n4();
                return false;
            case 1:
                m mVar = (m) this.b;
                if (mVar.x()) {
                    k kVar = Result.b;
                    mVar.resumeWith(new in.swiggy.android.clusterwidget.masthead.f(true, ((in.swiggy.android.mndutils.datamodel.e) obj3).f57119a));
                }
                return true;
            default:
                obj2.getClass();
                iVar.getClass();
                dataSource.getClass();
                ((Function0) obj3).invoke();
                return false;
        }
    }
}
