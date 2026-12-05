package in.swiggy.android.commonapp.search.compose.voice;

import in.swiggy.android.compose.search.navigation.g;
import in.swiggy.android.compose.search.navigation.t;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes4.dex */
public final class a implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f31817a;
    public final /* synthetic */ t b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ g f31818c;

    public a(b bVar, t tVar, g gVar) {
        this.f31817a = bVar;
        this.b = tVar;
        this.f31818c = gVar;
    }

    public final boolean a() {
        b bVar = this.f31817a;
        return bVar.f31825h == this && bVar.b() && ((Boolean) this.b.invoke()).booleanValue();
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        String str = (String) obj;
        String str2 = (String) obj2;
        str.getClass();
        str2.getClass();
        if (a()) {
            this.f31817a.a();
            this.f31818c.invoke(str, str2);
        }
        return Unit.f87273a;
    }
}
