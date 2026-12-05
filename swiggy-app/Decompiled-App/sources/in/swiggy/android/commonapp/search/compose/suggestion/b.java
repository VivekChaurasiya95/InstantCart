package in.swiggy.android.commonapp.search.compose.suggestion;

import androidx.compose.runtime.h1;
import java.io.Serializable;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class b implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31751a = 0;
    public final /* synthetic */ Serializable b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f31752c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f31753d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f31754e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f31755f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f31756g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f31757h;

    public /* synthetic */ b(in.swiggy.android.compose.search.suggestion.s sVar, d dVar, String str, String str2, String str3, String str4, in.swiggy.android.logging.error.a aVar) {
        this.f31752c = sVar;
        this.f31753d = dVar;
        this.b = str;
        this.f31754e = str2;
        this.f31755f = str3;
        this.f31756g = str4;
        this.f31757h = aVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f31751a;
        Object obj = this.f31756g;
        Object obj2 = this.f31757h;
        Object obj3 = this.f31755f;
        Object obj4 = this.f31754e;
        Serializable serializable = this.b;
        Object obj5 = this.f31753d;
        Object obj6 = this.f31752c;
        switch (i2) {
            case 0:
                ((in.swiggy.android.compose.search.suggestion.s) obj6).invoke();
                in.swiggy.android.logging.error.b.b(((d) obj5).f31765d, (String) serializable, (String) obj4, (String) obj3, (String) obj, (in.swiggy.android.logging.error.a) obj2, null);
                return Unit.f87273a;
            case 1:
                String str = (String) serializable;
                Function0 function0 = (Function0) obj6;
                androidx.compose.ui.focus.r rVar = (androidx.compose.ui.focus.r) obj5;
                h1 h1Var = (h1) obj3;
                h1 h1Var2 = (h1) obj;
                h1 h1Var3 = (h1) obj2;
                if (((Boolean) ((Function0) ((h1) obj4).getValue()).invoke()).booleanValue()) {
                    if (StringsKt.T(str)) {
                        ((Function0) h1Var3.getValue()).invoke();
                    } else {
                        h1Var.setValue(Boolean.FALSE);
                        function0.invoke();
                        ((Function1) h1Var2.getValue()).invoke("");
                        androidx.compose.ui.focus.r.a(rVar);
                    }
                }
                return Unit.f87273a;
            default:
                Ref$ObjectRef ref$ObjectRef = (Ref$ObjectRef) obj5;
                Ref$ObjectRef ref$ObjectRef2 = (Ref$ObjectRef) serializable;
                in.swiggy.android.commonsui.view.illustration.c cVar = (in.swiggy.android.commonsui.view.illustration.c) obj4;
                Ref$ObjectRef ref$ObjectRef3 = (Ref$ObjectRef) obj3;
                in.swiggy.android.logging.error.a aVar = (in.swiggy.android.logging.error.a) obj2;
                HashMap map = (HashMap) obj;
                in.swiggy.android.analytics.interfaces.a aVar2 = ((in.swiggy.android.viewmodelfactoryutils.error.j) obj6).f68424h;
                if (aVar2 != null) {
                    in.swiggy.android.logging.error.b.b(aVar2, (String) ref$ObjectRef.f87429a, (String) ref$ObjectRef2.f87429a, cVar.f32841a, (String) ref$ObjectRef3.f87429a, aVar, map);
                    return Unit.f87273a;
                }
                Intrinsics.l("eventHandler");
                throw null;
        }
    }

    public /* synthetic */ b(in.swiggy.android.viewmodelfactoryutils.error.j jVar, Ref$ObjectRef ref$ObjectRef, Ref$ObjectRef ref$ObjectRef2, in.swiggy.android.commonsui.view.illustration.c cVar, Ref$ObjectRef ref$ObjectRef3, in.swiggy.android.logging.error.a aVar, HashMap map) {
        this.f31752c = jVar;
        this.f31753d = ref$ObjectRef;
        this.b = ref$ObjectRef2;
        this.f31754e = cVar;
        this.f31755f = ref$ObjectRef3;
        this.f31757h = aVar;
        this.f31756g = map;
    }

    public /* synthetic */ b(String str, Function0 function0, androidx.compose.ui.focus.r rVar, h1 h1Var, h1 h1Var2, h1 h1Var3, h1 h1Var4) {
        this.b = str;
        this.f31752c = function0;
        this.f31753d = rVar;
        this.f31754e = h1Var;
        this.f31755f = h1Var2;
        this.f31756g = h1Var3;
        this.f31757h = h1Var4;
    }
}
