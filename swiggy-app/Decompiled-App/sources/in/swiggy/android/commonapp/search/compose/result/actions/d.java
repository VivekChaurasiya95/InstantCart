package in.swiggy.android.commonapp.search.compose.result.actions;

import androidx.fragment.app.FragmentManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes4.dex */
public final class d implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f31460a;
    public final /* synthetic */ FragmentManager b;

    public d(e eVar, FragmentManager fragmentManager) {
        this.f31460a = eVar;
        this.b = fragmentManager;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        this.f31460a.a(this.b);
        return Unit.f87273a;
    }
}
