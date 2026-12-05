package in.swiggy.android.feature.featureFlags.v2.usecase;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.ViewModelKt;
import com.bumptech.glide.d;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.mvvm.home.viewmodel.i;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.q;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends in.swiggy.android.mvvm.aarch.a {
    public static String p;
    public static String q;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ObservableBoolean f48743d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AppType f48744e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final dagger.a f48745f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final i f48746g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public dagger.a f48747h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public dagger.a f48748i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ObservableField f48749j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ObservableInt f48750k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ObservableField f48751l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f48752m;
    public String n;
    public String o;

    public b(ObservableBoolean observableBoolean, AppType appType, dagger.a aVar, i iVar) {
        observableBoolean.getClass();
        appType.getClass();
        this.f48743d = observableBoolean;
        this.f48744e = appType;
        this.f48745f = aVar;
        this.f48746g = iVar;
        this.f48749j = new ObservableField();
        this.f48750k = new ObservableInt();
        this.f48751l = new ObservableField(new LinkedHashMap());
    }

    public final void R3() {
        if (d.h0(this.f48744e)) {
            String str = p;
            if (str == null) {
                str = "";
            }
            String str2 = q;
            String str3 = str2 != null ? str2 : "";
            if (str.length() == 0 && str3.length() == 0) {
                return;
            }
            in.swiggy.android.tejas.feature.referee.models.a aVar = new in.swiggy.android.tejas.feature.referee.models.a(str, str3);
            p = null;
            q = null;
            in.swiggy.android.dovoucher.di.a.f47387a = true;
            dagger.a aVar2 = this.f48747h;
            if (aVar2 != null) {
                kotlinx.coroutines.flow.i.o(new q(((in.swiggy.android.tejas.feature.referee.b) aVar2.get()).b(aVar), new ToingRefereeUseCase$invokeApiCallIfNeeded$1(this, null), 3), ViewModelKt.getViewModelScope(this));
            } else {
                Intrinsics.l("giftRevealUseCase");
                throw null;
            }
        }
    }
}
