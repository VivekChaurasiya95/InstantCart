package in.swiggy.android.dagger;

import in.swiggy.android.dinersone.ui.bookingDeals.BookingCardListFragment;
import in.swiggy.android.dochatbot.ui.ChatBotScreenActivity;
import in.swiggy.android.imshoppinglist.shoppingListV2.listing.fragment.ShoppingListV2FullScreenFragment;
import in.swiggy.android.imshoppinglist.shoppingListV2.listing.fragment.ShoppingListV2HalfCard;
import in.swiggy.android.orderdetails.fragments.OrderDetailsFragment;

/* JADX INFO: loaded from: classes4.dex */
public final class z implements dagger.android.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40658a;
    public final w1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dagger.internal.e f40659c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dagger.internal.e f40660d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dagger.internal.e f40661e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final dagger.internal.e f40662f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final dagger.internal.e f40663g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final dagger.internal.e f40664h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final dagger.internal.e f40665i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Object f40666j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Object f40667k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final dagger.internal.e f40668l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final dagger.internal.e f40669m;
    public final dagger.internal.e n;

    public z(w1 w1Var, c2 c2Var, int i2) {
        this.f40658a = i2;
        this.b = w1Var;
        this.f40666j = c2Var;
        switch (i2) {
            case 4:
                this.f40667k = new a6(w1Var, c2Var, this, 1, 0);
                this.f40661e = new a6(w1Var, c2Var, this, 2, 0);
                this.f40659c = dagger.internal.f.a(new a6(w1Var, c2Var, this, 5, 0));
                this.f40660d = dagger.internal.f.a(new a6(w1Var, c2Var, this, 6, 0));
                this.f40662f = new a6(w1Var, c2Var, this, 4, 0);
                this.f40663g = new a6(w1Var, c2Var, this, 3, 0);
                this.f40668l = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.c(c2Var.f39388h, c2Var.f39383c, w1Var.r, (q4) c2Var.f39393m, w1Var.N, 13));
                this.f40669m = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(c2Var.f39388h, c2Var.f39383c, w1Var.r, (q4) c2Var.f39393m, w1Var.N, w1Var.E3, 14));
                this.f40664h = new a6(w1Var, c2Var, this, 7, 0);
                this.f40665i = dagger.internal.c.a(new in.swiggy.android.imOverlay.multivariant.viewmodel.f(w1Var.t, w1Var.r, w1Var.N, w1Var.f40459d, w1Var.E7, w1Var.L7, w1Var.o, w1Var.K7, k0.p(w1Var.r, w1Var.f40467l)));
                this.n = new a6(w1Var, c2Var, this, 0, 0);
                break;
            default:
                int i3 = 29;
                this.f40667k = new f3(w1Var, c2Var, this, 1, i3);
                this.f40661e = new f3(w1Var, c2Var, this, 2, i3);
                this.f40659c = dagger.internal.f.a(new f3(w1Var, c2Var, this, 5, i3));
                this.f40660d = dagger.internal.f.a(new f3(w1Var, c2Var, this, 6, i3));
                this.f40662f = new f3(w1Var, c2Var, this, 4, i3);
                this.f40663g = new f3(w1Var, c2Var, this, 3, i3);
                this.f40668l = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.c(c2Var.f39388h, c2Var.f39383c, w1Var.r, (q4) c2Var.f39393m, w1Var.N, 13));
                this.f40669m = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(c2Var.f39388h, c2Var.f39383c, w1Var.r, (q4) c2Var.f39393m, w1Var.N, w1Var.E3, 14));
                this.f40664h = new f3(w1Var, c2Var, this, 7, 29);
                this.f40665i = dagger.internal.c.a(new in.swiggy.android.imOverlay.multivariant.viewmodel.f(w1Var.t, w1Var.r, w1Var.N, w1Var.f40459d, w1Var.E7, w1Var.L7, w1Var.o, w1Var.K7, k0.p(w1Var.r, w1Var.f40467l)));
                this.n = new f3(w1Var, c2Var, this, 0, 29);
                break;
        }
    }

    @Override // dagger.android.b
    public final void inject(Object obj) {
        int i2 = this.f40658a;
        Object obj2 = this.f40667k;
        Object obj3 = this.f40666j;
        w1 w1Var = this.b;
        dagger.internal.e eVar = this.n;
        switch (i2) {
            case 0:
                BookingCardListFragment bookingCardListFragment = (BookingCardListFragment) obj;
                bookingCardListFragment.O = (dagger.android.c) ((k) ((r) obj2).f40210d).get();
                bookingCardListFragment.Q = (k) eVar;
                bookingCardListFragment.X = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                bookingCardListFragment.Y = dagger.internal.b.a(w1Var.E2);
                bookingCardListFragment.c0 = (in.swiggy.android.discovery.services.a) this.f40665i.get();
                bookingCardListFragment.p0 = (in.swiggy.android.apputils.d0) w1Var.l3.get();
                break;
            case 1:
                ChatBotScreenActivity chatBotScreenActivity = (ChatBotScreenActivity) obj;
                chatBotScreenActivity.f27359i = (dagger.android.c) ((k) this.f40668l).get();
                chatBotScreenActivity.f57505k = (k) this.f40669m;
                chatBotScreenActivity.q = (in.swiggy.android.commonsui.ui.arch.navigation.a) this.f40659c.get();
                chatBotScreenActivity.r = dagger.internal.b.a(w1Var.f40463h);
                chatBotScreenActivity.s = dagger.internal.b.a(w1Var.E2);
                chatBotScreenActivity.t = dagger.internal.b.a(w1Var.t);
                break;
            case 2:
                OrderDetailsFragment orderDetailsFragment = (OrderDetailsFragment) obj;
                orderDetailsFragment.O = (dagger.android.c) ((q4) ((a0) obj2).f39301e).get();
                orderDetailsFragment.Q = (v3) eVar;
                orderDetailsFragment.X = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                orderDetailsFragment.Y = dagger.internal.b.a(w1Var.E2);
                orderDetailsFragment.c0 = (in.swiggy.android.repositories.interfaces.a) w1Var.o.get();
                break;
            case 3:
                ShoppingListV2FullScreenFragment shoppingListV2FullScreenFragment = (ShoppingListV2FullScreenFragment) obj;
                c2 c2Var = (c2) obj3;
                shoppingListV2FullScreenFragment.O = (dagger.android.c) ((q4) c2Var.u).get();
                shoppingListV2FullScreenFragment.Q = (f3) eVar;
                shoppingListV2FullScreenFragment.X = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                shoppingListV2FullScreenFragment.Y = dagger.internal.b.a(w1Var.E2);
                shoppingListV2FullScreenFragment.c0 = dagger.internal.b.a(c2Var.f39388h);
                break;
            default:
                ShoppingListV2HalfCard shoppingListV2HalfCard = (ShoppingListV2HalfCard) obj;
                c2 c2Var2 = (c2) obj3;
                shoppingListV2HalfCard.x1 = (dagger.android.c) ((q4) c2Var2.u).get();
                shoppingListV2HalfCard.A1 = (a6) eVar;
                shoppingListV2HalfCard.Z1 = dagger.internal.b.a(c2Var2.f39388h);
                break;
        }
    }

    public z(w1 w1Var, r rVar, BookingCardListFragment bookingCardListFragment) {
        this.f40658a = 0;
        this.b = w1Var;
        this.f40667k = rVar;
        this.f40666j = bookingCardListFragment;
        this.f40659c = dagger.internal.b.b(new k(w1Var, this, 1, 6));
        this.f40660d = dagger.internal.b.b(new k(w1Var, this, 2, 6));
        this.f40661e = dagger.internal.f.a(new k(w1Var, this, 3, 6));
        this.f40662f = dagger.internal.f.a(new k(w1Var, this, 4, 6));
        this.f40663g = dagger.internal.b.b(new k(w1Var, this, 6, 6));
        dagger.internal.e eVarB = dagger.internal.b.b(new k(w1Var, this, 5, 6));
        this.f40664h = eVarB;
        this.f40668l = dagger.internal.c.a(new in.swiggy.android.dovoucher.viewmodels.g(dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.v(w1Var.N, w1Var.l3, w1Var.K7, w1Var.L7, w1Var.r, w1Var.t, eVarB, w1Var.U7, 2)), w1Var.Q, w1Var.L7, w1Var.K7, this.f40664h, w1Var.N, w1Var.t, w1Var.u5, w1Var.r, w1Var.s, w1Var.f40465j, 3));
        this.f40669m = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.n(w1Var.t, w1Var.r, w1Var.N, w1Var.f40459d, 8));
        this.n = new k(w1Var, this, 0, 6);
        this.f40665i = dagger.internal.b.b(new k(w1Var, this, 7, 6));
    }

    public z(w1 w1Var, ChatBotScreenActivity chatBotScreenActivity) {
        this.f40658a = 1;
        this.b = w1Var;
        this.f40666j = chatBotScreenActivity;
        this.f40667k = new k(w1Var, this, 1, 13);
        this.f40668l = new k(w1Var, this, 0, 13);
        this.f40669m = new k(w1Var, this, 2, 13);
        this.f40659c = dagger.internal.b.b(new k(w1Var, this, 3, 13));
        this.f40660d = dagger.internal.b.b(new k(w1Var, this, 4, 13));
        this.f40661e = dagger.internal.b.b(new k(w1Var, this, 5, 13));
        this.f40662f = dagger.internal.b.b(new k(w1Var, this, 8, 13));
        this.f40663g = dagger.internal.b.b(new k(w1Var, this, 7, 13));
        this.f40664h = dagger.internal.b.b(new k(w1Var, this, 9, 13));
        this.f40665i = dagger.internal.b.b(new k(w1Var, this, 6, 13));
        this.n = dagger.internal.b.b(new k(w1Var, this, 10, 13));
    }

    public z(w1 w1Var, a0 a0Var, OrderDetailsFragment orderDetailsFragment) {
        this.f40658a = 2;
        this.b = w1Var;
        this.f40667k = a0Var;
        this.f40666j = orderDetailsFragment;
        this.f40659c = dagger.internal.b.b(new v3(w1Var, this, 3, 29));
        dagger.internal.e eVarB = dagger.internal.b.b(new v3(w1Var, this, 2, 29));
        this.f40660d = eVarB;
        this.f40668l = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.n(w1Var.o, w1Var.e1, w1Var.f40459d, eVarB, 23));
        this.f40661e = dagger.internal.b.b(new v3(w1Var, this, 1, 29));
        this.f40669m = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.c(w1Var.e1, w1Var.f40459d, w1Var.f40466k, w1Var.s, w1Var.r, 14));
        this.f40662f = dagger.internal.b.b(new v3(w1Var, this, 4, 29));
        this.f40663g = dagger.internal.b.b(new v3(w1Var, this, 5, 29));
        dagger.internal.e eVar = w1Var.v;
        v1 v1Var = w1Var.w7;
        dagger.internal.e eVar2 = w1Var.x1;
        v1 v1Var2 = w1Var.m3;
        dagger.internal.e eVar3 = w1Var.I5;
        dagger.internal.e eVar4 = w1Var.o;
        dagger.internal.e eVar5 = w1Var.f40459d;
        v1 v1Var3 = w1Var.r;
        dagger.internal.a aVar = w1Var.N;
        dagger.internal.e eVar6 = w1Var.t;
        dagger.internal.c cVarA = dagger.internal.c.a(new in.swiggy.android.base.i(eVar, v1Var, eVar2, v1Var2, eVar3, eVar4, eVar5, v1Var3, v1Var3, aVar, eVar6, eVar6, w1Var.f40466k, w1Var.Q, w1Var.f40465j, w1Var.u5, 0));
        v3 v3Var = new v3(w1Var, this, 6, 29);
        dagger.internal.e eVar7 = w1Var.v;
        v1 v1Var4 = w1Var.w7;
        dagger.internal.e eVar8 = w1Var.x1;
        v1 v1Var5 = w1Var.m3;
        dagger.internal.e eVar9 = w1Var.I5;
        dagger.internal.e eVar10 = w1Var.o;
        dagger.internal.e eVar11 = w1Var.f40459d;
        v1 v1Var6 = w1Var.r;
        dagger.internal.a aVar2 = w1Var.N;
        dagger.internal.e eVar12 = w1Var.t;
        this.f40664h = dagger.internal.c.a(new in.swiggy.android.accounts.viewmodel.n(eVar7, v1Var4, eVar8, v1Var5, eVar9, eVar10, eVar11, v1Var6, v1Var6, aVar2, eVar12, eVar12, w1Var.f40466k, w1Var.Q, w1Var.f40465j, w1Var.u5, w1Var.u8, cVarA, w1Var.s, v3Var));
        this.f40665i = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.t, w1Var.r, w1Var.N, w1Var.f40459d, w1Var.E7, w1Var.v8, 19));
        this.n = new v3(w1Var, this, 0, 29);
    }
}
