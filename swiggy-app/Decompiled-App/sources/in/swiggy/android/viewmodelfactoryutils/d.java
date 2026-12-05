package in.swiggy.android.viewmodelfactoryutils;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.work.impl.model.p;
import in.swiggy.android.commonsui.view.illustration.Action;
import in.swiggy.android.view.filtergroup.s;
import java.util.Iterator;
import java.util.LinkedHashSet;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.c0;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes7.dex */
public final class d extends in.swiggy.android.mvvm.aarch.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ObservableInt f68373d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ObservableField f68374e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ObservableField f68375f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ObservableField f68376g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ObservableBoolean f68377h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ObservableField f68378i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ObservableField f68379j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ObservableField f68380k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Function0 f68381l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public dagger.a f68382m;
    public final Lazy n;

    public d(int i2, String str) {
        str.getClass();
        this.f68373d = new ObservableInt(i2);
        this.f68374e = new ObservableField("");
        this.f68375f = new ObservableField(str);
        this.f68376g = new ObservableField("");
        this.f68377h = new ObservableBoolean(false);
        this.f68378i = new ObservableField();
        this.f68379j = new ObservableField();
        this.f68380k = new ObservableField("");
        this.n = LazyKt.lazy(new s(this, 3));
    }

    public final c0 R3() {
        return (c0) this.n.getF87262a();
    }

    public final void S3(String str, String str2, in.swiggy.android.widget.grid.meals.view.di.a aVar, LinkedHashSet linkedHashSet) {
        str.getClass();
        str2.getClass();
        ObservableField observableField = this.f68380k;
        observableField.f("");
        ObservableBoolean observableBoolean = this.f68377h;
        final int i2 = 0;
        observableBoolean.f(false);
        this.f68381l = null;
        this.f68375f.f(str);
        this.f68376g.f(str2);
        boolean z = aVar instanceof in.swiggy.android.commonsui.model.c;
        ObservableField observableField2 = this.f68374e;
        if (z) {
            this.f68373d.f(((in.swiggy.android.commonsui.model.c) aVar).f32300e);
            observableField2.f("");
        } else {
            if (!(aVar instanceof in.swiggy.android.commonsui.model.d)) {
                p.j();
                return;
            }
            in.swiggy.android.dls.imageloading.e eVar = ((in.swiggy.android.commonsui.model.d) aVar).f32301e;
            observableField2.f(eVar.f45173a);
            this.f68378i.f(eVar.b);
            this.f68379j.f(eVar.f45174c);
        }
        if (linkedHashSet != null) {
            Iterator it = linkedHashSet.iterator();
            while (it.hasNext()) {
                final in.swiggy.android.commonsui.view.illustration.c cVar = (in.swiggy.android.commonsui.view.illustration.c) it.next();
                String str3 = cVar.f32841a;
                if (str3 != null && !StringsKt.T(str3)) {
                    String str4 = cVar.b;
                    final int i3 = 1;
                    if (Intrinsics.e(str4, Action.LOGIN_WITH_PHONE_NUMBER.getKey())) {
                        observableBoolean.f(true);
                        c0 c0VarR3 = R3();
                        in.swiggy.android.dlsutils.state.a aVarA = in.swiggy.android.dlsutils.state.a.a((in.swiggy.android.dlsutils.state.a) ((q0) R3()).getValue(), str3 == null ? "" : str3, str3 == null ? "" : str3, null, new Function0() { // from class: in.swiggy.android.viewmodelfactoryutils.c
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                int i4 = i2;
                                in.swiggy.android.commonsui.view.illustration.c cVar2 = cVar;
                                switch (i4) {
                                    case 0:
                                        cVar2.f32842c.invoke();
                                        break;
                                    default:
                                        cVar2.f32842c.invoke();
                                        break;
                                }
                                return Unit.f87273a;
                            }
                        }, null, 131060);
                        q0 q0Var = (q0) c0VarR3;
                        q0Var.getClass();
                        q0Var.l(null, aVarA);
                    } else if (Intrinsics.e(str4, Action.CHANGE_LOCATION.getKey()) || Intrinsics.e(str4, Action.REFRESH_PAGE.getKey())) {
                        observableField.f(str3);
                        this.f68381l = new Function0() { // from class: in.swiggy.android.viewmodelfactoryutils.c
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                int i4 = i3;
                                in.swiggy.android.commonsui.view.illustration.c cVar2 = cVar;
                                switch (i4) {
                                    case 0:
                                        cVar2.f32842c.invoke();
                                        break;
                                    default:
                                        cVar2.f32842c.invoke();
                                        break;
                                }
                                return Unit.f87273a;
                            }
                        };
                    }
                }
            }
        }
    }
}
