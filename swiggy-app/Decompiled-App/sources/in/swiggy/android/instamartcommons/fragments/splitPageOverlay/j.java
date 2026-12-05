package in.swiggy.android.instamartcommons.fragments.splitPageOverlay;

import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.imCart.listeners.n;
import in.swiggy.android.imCart.q;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;

/* JADX INFO: loaded from: classes6.dex */
public final class j extends in.swiggy.android.mvvm.aarch.a implements in.swiggy.android.discovery.interfaces.g {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f55114d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f55115e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f55116f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final HashMap f55117g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public dagger.a f55118h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public dagger.a f55119i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public dagger.a f55120j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final HashMap f55121k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final BusinessLine f55122l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ObservableArrayList f55123m;
    public final ObservableInt n;
    public final ObservableInt o;
    public final ObservableInt p;
    public final Lazy q;
    public final in.swiggy.android.dinersone.viewmodel.scenes.h r;
    public final Lazy s;
    public final ObservableBoolean t;
    public final ObservableField u;

    public j(String str, String str2, ArrayList arrayList, HashMap map) {
        str.getClass();
        this.f55114d = str;
        this.f55115e = str2;
        this.f55116f = arrayList;
        this.f55117g = map;
        this.f55121k = new HashMap();
        this.f55122l = BusinessLine.Instamart;
        this.f55123m = new ObservableArrayList();
        this.n = new ObservableInt(-1);
        this.o = new ObservableInt(0);
        this.p = new ObservableInt(0);
        this.q = LazyKt.lazy(new i(this, 2));
        this.r = new in.swiggy.android.dinersone.viewmodel.scenes.h(3);
        this.s = LazyKt.lazy(new i(this, 3));
        this.t = new ObservableBoolean();
        this.u = new ObservableField(new Pair(null, -1));
    }

    @Override // in.swiggy.android.discovery.interfaces.g
    public final void F3(q qVar, String str) {
        qVar.getClass();
    }

    @Override // in.swiggy.android.discovery.interfaces.g
    public final void R1() {
        this.f55123m.clear();
    }

    @Override // in.swiggy.android.discovery.interfaces.g
    public final void Y0(boolean z) {
        ObservableArrayList observableArrayList = this.f55123m;
        observableArrayList.getClass();
        ArrayList arrayList = new ArrayList();
        for (Object obj : observableArrayList) {
            if (obj instanceof n) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((n) it.next()).f(z);
        }
    }

    @Override // in.swiggy.android.discovery.interfaces.g
    public final ObservableArrayList c3() {
        return this.f55123m;
    }

    @Override // in.swiggy.android.discovery.interfaces.g
    public final ObservableInt g() {
        return this.o;
    }

    @Override // in.swiggy.android.discovery.interfaces.g
    public final void g0(in.swiggy.android.imCart.operations.i iVar) {
        iVar.getClass();
        ObservableArrayList observableArrayList = this.f55123m;
        observableArrayList.getClass();
        ArrayList arrayList = new ArrayList();
        for (Object obj : observableArrayList) {
            if (obj instanceof in.swiggy.android.imCart.listeners.b) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((in.swiggy.android.imCart.listeners.b) it.next()).n1(iVar);
        }
    }

    @Override // in.swiggy.android.discovery.interfaces.g
    public final ObservableInt p1() {
        return this.n;
    }

    @Override // in.swiggy.android.discovery.interfaces.g
    public final ObservableInt w3() {
        return this.p;
    }
}
