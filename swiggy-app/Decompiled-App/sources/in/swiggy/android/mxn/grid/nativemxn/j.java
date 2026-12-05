package in.swiggy.android.mxn.grid.nativemxn;

import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.gridsectionfactory.view.a f59459a;
    public final Lazy b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Lazy f59460c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Lazy f59461d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Lazy f59462e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Lazy f59463f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Lazy f59464g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Lazy f59465h;

    public j(in.swiggy.android.gridsectionfactory.view.a aVar) {
        aVar.getClass();
        this.f59459a = aVar;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.b = LazyKt.lazy(lazyThreadSafetyMode, (Function0) new in.swiggy.android.mvvm.p(29));
        final int i2 = 0;
        this.f59460c = LazyKt.lazy(lazyThreadSafetyMode, new Function0(this) { // from class: in.swiggy.android.mxn.grid.nativemxn.h
            public final /* synthetic */ j b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                j jVar = this.b;
                switch (i3) {
                    case 0:
                        HashMap map = (HashMap) jVar.b.getF87262a();
                        map.putAll(jVar.f59459a.f51724a);
                        return map;
                    case 1:
                        HashMap map2 = (HashMap) jVar.f59461d.getF87262a();
                        map2.putAll(jVar.f59459a.f51724a);
                        return map2;
                    default:
                        HashMap map3 = (HashMap) jVar.f59463f.getF87262a();
                        map3.putAll(jVar.f59459a.f51724a);
                        return map3;
                }
            }
        });
        i iVar = new i(i2);
        Lazy lazy = in.swiggy.android.commons.utils.p.f32020a;
        this.f59461d = LazyKt.lazy(lazyThreadSafetyMode, (Function0) iVar);
        final int i3 = 1;
        this.f59462e = LazyKt.lazy(lazyThreadSafetyMode, new Function0(this) { // from class: in.swiggy.android.mxn.grid.nativemxn.h
            public final /* synthetic */ j b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                j jVar = this.b;
                switch (i4) {
                    case 0:
                        HashMap map = (HashMap) jVar.b.getF87262a();
                        map.putAll(jVar.f59459a.f51724a);
                        return map;
                    case 1:
                        HashMap map2 = (HashMap) jVar.f59461d.getF87262a();
                        map2.putAll(jVar.f59459a.f51724a);
                        return map2;
                    default:
                        HashMap map3 = (HashMap) jVar.f59463f.getF87262a();
                        map3.putAll(jVar.f59459a.f51724a);
                        return map3;
                }
            }
        });
        this.f59463f = LazyKt.lazy(lazyThreadSafetyMode, (Function0) new i(i3));
        final int i4 = 2;
        this.f59464g = LazyKt.lazy(lazyThreadSafetyMode, new Function0(this) { // from class: in.swiggy.android.mxn.grid.nativemxn.h
            public final /* synthetic */ j b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i4;
                j jVar = this.b;
                switch (i5) {
                    case 0:
                        HashMap map = (HashMap) jVar.b.getF87262a();
                        map.putAll(jVar.f59459a.f51724a);
                        return map;
                    case 1:
                        HashMap map2 = (HashMap) jVar.f59461d.getF87262a();
                        map2.putAll(jVar.f59459a.f51724a);
                        return map2;
                    default:
                        HashMap map3 = (HashMap) jVar.f59463f.getF87262a();
                        map3.putAll(jVar.f59459a.f51724a);
                        return map3;
                }
            }
        });
        this.f59465h = LazyKt.lazy(lazyThreadSafetyMode, (Function0) new i(i4));
    }

    public final HashMap a() {
        return (HashMap) this.f59460c.getF87262a();
    }
}
