package in.swiggy.android.imshoppinglist.shoppingListV2.search.query;

import android.view.View;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableFloat;
import androidx.databinding.ObservableInt;
import in.swiggy.android.imOverlay.multivariant.viewmodel.j;
import io.reactivex.BackpressureStrategy;
import io.reactivex.internal.operators.flowable.a0;
import io.reactivex.internal.subscribers.LambdaSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes6.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.accounts.fragmentservices.impl.e f53302a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f53303c = "";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f53304d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ObservableInt f53305e = new ObservableInt(in.swiggy.android.commonapp_kit.c.textview_border);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ObservableBoolean f53306f = new ObservableBoolean(false);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ObservableBoolean f53307g = new ObservableBoolean(false);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ObservableField f53308h = new ObservableField("");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ObservableField f53309i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ObservableBoolean f53310j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ObservableBoolean f53311k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ObservableInt f53312l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ObservableFloat f53313m;
    public final Lazy n;
    public final Lazy o;
    public final LambdaSubscriber p;
    public in.swiggy.dls.componentkit.searchbar.hint.b q;
    public final f r;
    public final Lazy s;
    public final b t;
    public final b u;
    public final ObservableBoolean v;
    public final ObservableField w;
    public final b x;

    /* JADX WARN: Type inference failed for: r12v21, types: [in.swiggy.android.imshoppinglist.shoppingListV2.search.query.b] */
    /* JADX WARN: Type inference failed for: r12v22, types: [in.swiggy.android.imshoppinglist.shoppingListV2.search.query.b] */
    /* JADX WARN: Type inference failed for: r12v25, types: [in.swiggy.android.imshoppinglist.shoppingListV2.search.query.b] */
    public g(in.swiggy.android.accounts.fragmentservices.impl.e eVar, int i2, dagger.a aVar) {
        this.f53302a = eVar;
        this.b = i2;
        final int i3 = 0;
        ObservableField observableField = new ObservableField("");
        this.f53309i = observableField;
        this.f53310j = new ObservableBoolean(false);
        this.f53311k = new ObservableBoolean();
        this.f53312l = new ObservableInt(270);
        this.f53313m = new ObservableFloat(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        this.n = LazyKt.lazy(new j(27));
        final int i4 = 1;
        this.o = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.imshoppinglist.shoppingListV2.search.query.b
            public final /* synthetic */ g b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i4;
                final g gVar = this.b;
                switch (i5) {
                    case 0:
                        gVar.w.f(Boolean.FALSE);
                        n.w((d0) gVar.n.getF87262a(), null, null, new ShoppingListSearchQueryViewModel$changeCrossButtonVisibility$1(gVar, false, null), 3);
                        ObservableField observableField2 = gVar.f53309i;
                        String str = (String) observableField2.b;
                        if (str != null && str.length() != 0) {
                            observableField2.f("");
                        }
                        gVar.f53303c = "";
                        ((in.swiggy.android.imshoppinglist.shoppingListV2.search.g) gVar.f53302a.f29598c).invoke();
                        gVar.f53311k.f(true);
                        gVar.f53306f.f(true);
                        return Unit.f87273a;
                    case 1:
                        return new e(gVar);
                    case 2:
                        return new View.OnFocusChangeListener() { // from class: in.swiggy.android.imshoppinglist.shoppingListV2.search.query.a
                            @Override // android.view.View.OnFocusChangeListener
                            public final void onFocusChange(View view, boolean z) {
                                if (z) {
                                    gVar.f53307g.f(true);
                                }
                            }
                        };
                    case 3:
                        gVar.f53307g.f(true);
                        gVar.f53311k.f(true);
                        gVar.f53306f.f(true);
                        return Boolean.FALSE;
                    default:
                        gVar.f53311k.f(true);
                        gVar.f53306f.f(true);
                        return Unit.f87273a;
                }
            }
        });
        CharSequence charSequence = (CharSequence) observableField.b;
        this.q = new in.swiggy.dls.componentkit.searchbar.hint.b(false, new in.swiggy.dls.componentkit.searchbar.hint.a(charSequence == null || charSequence.length() == 0, null, "Search for items to add to list", null, false, null, 58), null, null, 0L, 0L, 237);
        f fVar = new f(this);
        this.r = fVar;
        final int i5 = 2;
        this.s = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.imshoppinglist.shoppingListV2.search.query.b
            public final /* synthetic */ g b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i6 = i5;
                final g gVar = this.b;
                switch (i6) {
                    case 0:
                        gVar.w.f(Boolean.FALSE);
                        n.w((d0) gVar.n.getF87262a(), null, null, new ShoppingListSearchQueryViewModel$changeCrossButtonVisibility$1(gVar, false, null), 3);
                        ObservableField observableField2 = gVar.f53309i;
                        String str = (String) observableField2.b;
                        if (str != null && str.length() != 0) {
                            observableField2.f("");
                        }
                        gVar.f53303c = "";
                        ((in.swiggy.android.imshoppinglist.shoppingListV2.search.g) gVar.f53302a.f29598c).invoke();
                        gVar.f53311k.f(true);
                        gVar.f53306f.f(true);
                        return Unit.f87273a;
                    case 1:
                        return new e(gVar);
                    case 2:
                        return new View.OnFocusChangeListener() { // from class: in.swiggy.android.imshoppinglist.shoppingListV2.search.query.a
                            @Override // android.view.View.OnFocusChangeListener
                            public final void onFocusChange(View view, boolean z) {
                                if (z) {
                                    gVar.f53307g.f(true);
                                }
                            }
                        };
                    case 3:
                        gVar.f53307g.f(true);
                        gVar.f53311k.f(true);
                        gVar.f53306f.f(true);
                        return Boolean.FALSE;
                    default:
                        gVar.f53311k.f(true);
                        gVar.f53306f.f(true);
                        return Unit.f87273a;
                }
            }
        });
        observableField.z(fVar);
        LambdaSubscriber lambdaSubscriber = this.p;
        if (lambdaSubscriber != null) {
            SubscriptionHelper.cancel(lambdaSubscriber);
        }
        in.swiggy.android.commonsui.extensions.b bVar = new in.swiggy.android.commonsui.extensions.b(observableField, 0);
        BackpressureStrategy backpressureStrategy = BackpressureStrategy.BUFFER;
        int i6 = io.reactivex.d.f86431a;
        io.reactivex.internal.functions.d.b(backpressureStrategy, "mode is null");
        a0 a0VarI = new io.reactivex.internal.operators.flowable.d(bVar, backpressureStrategy).e(300L).p(io.reactivex.schedulers.f.f86927c).i(io.reactivex.android.schedulers.b.a());
        final c cVar = new c(this);
        io.reactivex.functions.b bVar2 = new io.reactivex.functions.b() { // from class: in.swiggy.android.imshoppinglist.shoppingListV2.search.query.d
            @Override // io.reactivex.functions.b
            public final void accept(Object obj) {
                int i7 = i3;
                Function1 function1 = cVar;
                switch (i7) {
                    case 0:
                        ((c) function1).invoke(obj);
                        break;
                    default:
                        ((in.swiggy.android.fragments.j) function1).invoke(obj);
                        break;
                }
            }
        };
        final in.swiggy.android.fragments.j jVar = new in.swiggy.android.fragments.j(24);
        this.p = (LambdaSubscriber) a0VarI.l(bVar2, new io.reactivex.functions.b() { // from class: in.swiggy.android.imshoppinglist.shoppingListV2.search.query.d
            @Override // io.reactivex.functions.b
            public final void accept(Object obj) {
                int i7 = i4;
                Function1 function1 = jVar;
                switch (i7) {
                    case 0:
                        ((c) function1).invoke(obj);
                        break;
                    default:
                        ((in.swiggy.android.fragments.j) function1).invoke(obj);
                        break;
                }
            }
        });
        final int i7 = 3;
        this.t = new Function0(this) { // from class: in.swiggy.android.imshoppinglist.shoppingListV2.search.query.b
            public final /* synthetic */ g b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i8 = i7;
                final g gVar = this.b;
                switch (i8) {
                    case 0:
                        gVar.w.f(Boolean.FALSE);
                        n.w((d0) gVar.n.getF87262a(), null, null, new ShoppingListSearchQueryViewModel$changeCrossButtonVisibility$1(gVar, false, null), 3);
                        ObservableField observableField2 = gVar.f53309i;
                        String str = (String) observableField2.b;
                        if (str != null && str.length() != 0) {
                            observableField2.f("");
                        }
                        gVar.f53303c = "";
                        ((in.swiggy.android.imshoppinglist.shoppingListV2.search.g) gVar.f53302a.f29598c).invoke();
                        gVar.f53311k.f(true);
                        gVar.f53306f.f(true);
                        return Unit.f87273a;
                    case 1:
                        return new e(gVar);
                    case 2:
                        return new View.OnFocusChangeListener() { // from class: in.swiggy.android.imshoppinglist.shoppingListV2.search.query.a
                            @Override // android.view.View.OnFocusChangeListener
                            public final void onFocusChange(View view, boolean z) {
                                if (z) {
                                    gVar.f53307g.f(true);
                                }
                            }
                        };
                    case 3:
                        gVar.f53307g.f(true);
                        gVar.f53311k.f(true);
                        gVar.f53306f.f(true);
                        return Boolean.FALSE;
                    default:
                        gVar.f53311k.f(true);
                        gVar.f53306f.f(true);
                        return Unit.f87273a;
                }
            }
        };
        final int i8 = 4;
        this.u = new Function0(this) { // from class: in.swiggy.android.imshoppinglist.shoppingListV2.search.query.b
            public final /* synthetic */ g b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i9 = i8;
                final g gVar = this.b;
                switch (i9) {
                    case 0:
                        gVar.w.f(Boolean.FALSE);
                        n.w((d0) gVar.n.getF87262a(), null, null, new ShoppingListSearchQueryViewModel$changeCrossButtonVisibility$1(gVar, false, null), 3);
                        ObservableField observableField2 = gVar.f53309i;
                        String str = (String) observableField2.b;
                        if (str != null && str.length() != 0) {
                            observableField2.f("");
                        }
                        gVar.f53303c = "";
                        ((in.swiggy.android.imshoppinglist.shoppingListV2.search.g) gVar.f53302a.f29598c).invoke();
                        gVar.f53311k.f(true);
                        gVar.f53306f.f(true);
                        return Unit.f87273a;
                    case 1:
                        return new e(gVar);
                    case 2:
                        return new View.OnFocusChangeListener() { // from class: in.swiggy.android.imshoppinglist.shoppingListV2.search.query.a
                            @Override // android.view.View.OnFocusChangeListener
                            public final void onFocusChange(View view, boolean z) {
                                if (z) {
                                    gVar.f53307g.f(true);
                                }
                            }
                        };
                    case 3:
                        gVar.f53307g.f(true);
                        gVar.f53311k.f(true);
                        gVar.f53306f.f(true);
                        return Boolean.FALSE;
                    default:
                        gVar.f53311k.f(true);
                        gVar.f53306f.f(true);
                        return Unit.f87273a;
                }
            }
        };
        this.v = new ObservableBoolean(false);
        this.w = new ObservableField();
        this.x = new Function0(this) { // from class: in.swiggy.android.imshoppinglist.shoppingListV2.search.query.b
            public final /* synthetic */ g b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i9 = i3;
                final g gVar = this.b;
                switch (i9) {
                    case 0:
                        gVar.w.f(Boolean.FALSE);
                        n.w((d0) gVar.n.getF87262a(), null, null, new ShoppingListSearchQueryViewModel$changeCrossButtonVisibility$1(gVar, false, null), 3);
                        ObservableField observableField2 = gVar.f53309i;
                        String str = (String) observableField2.b;
                        if (str != null && str.length() != 0) {
                            observableField2.f("");
                        }
                        gVar.f53303c = "";
                        ((in.swiggy.android.imshoppinglist.shoppingListV2.search.g) gVar.f53302a.f29598c).invoke();
                        gVar.f53311k.f(true);
                        gVar.f53306f.f(true);
                        return Unit.f87273a;
                    case 1:
                        return new e(gVar);
                    case 2:
                        return new View.OnFocusChangeListener() { // from class: in.swiggy.android.imshoppinglist.shoppingListV2.search.query.a
                            @Override // android.view.View.OnFocusChangeListener
                            public final void onFocusChange(View view, boolean z) {
                                if (z) {
                                    gVar.f53307g.f(true);
                                }
                            }
                        };
                    case 3:
                        gVar.f53307g.f(true);
                        gVar.f53311k.f(true);
                        gVar.f53306f.f(true);
                        return Boolean.FALSE;
                    default:
                        gVar.f53311k.f(true);
                        gVar.f53306f.f(true);
                        return Unit.f87273a;
                }
            }
        };
    }

    public final void a(String str, boolean z) {
        if (StringsKt.T(this.f53303c)) {
            this.f53303c = androidx.compose.ui.unit.a.g();
        }
        for (in.swiggy.android.searchcommons.emoji.a aVar : this.f53304d) {
            aVar.getClass();
            str.getClass();
            str = aVar.a(str, true);
        }
        this.f53308h.f(str);
        if (this.f53311k.b || z) {
            ((Function1) this.f53302a.b).invoke(str);
        }
        boolean z2 = this.f53306f.b;
        ObservableInt observableInt = this.f53305e;
        if (z2) {
            observableInt.f(in.swiggy.android.commonapp_kit.c.im_search_bar_bg);
        } else {
            observableInt.f(in.swiggy.android.commonapp_kit.c.im_search_bar_bg);
        }
    }
}
