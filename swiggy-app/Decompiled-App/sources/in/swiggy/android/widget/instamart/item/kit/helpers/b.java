package in.swiggy.android.widget.instamart.item.kit.helpers;

import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.tejas.feature.listing.v;
import in.swiggy.android.widget.grid.dish.first.compose.b0;
import io.reactivex.s;
import kotlin.collections.a0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class b implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f74386a;
    public final /* synthetic */ Object b;

    public /* synthetic */ b(Object obj, int i2) {
        this.f74386a = i2;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f74386a;
        Object obj = this.b;
        char c2 = 1;
        char c3 = 1;
        final int i3 = 0;
        switch (i2) {
            case 0:
                return com.airbnb.lottie.compose.a.i("true", ((IFeatureFlags) obj).getValue("android_wishlist_feature_flag"), false);
            case 1:
                IFeatureFlags iFeatureFlags = (IFeatureFlags) obj;
                iFeatureFlags.getClass();
                return Boolean.valueOf(com.facebook.appevents.j.O(iFeatureFlags.getValue("shopping_list_enabled"), com.facebook.appevents.j.O(v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false)) && com.facebook.appevents.j.O(iFeatureFlags.getValue("android_shopping_list_v2_enabled"), com.facebook.appevents.j.O(v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false)));
            default:
                i iVar = (i) obj;
                k kVar = iVar.f74404d;
                io.reactivex.subjects.b bVar = kVar.f74420g;
                s sVar = io.reactivex.schedulers.f.f86927c;
                io.reactivex.j jVarObserveOn = bVar.subscribeOn(sVar).observeOn(io.reactivex.android.schedulers.b.a());
                final f fVar = new f(iVar, c3 == true ? 1 : 0);
                final int i4 = 3;
                io.reactivex.functions.b bVar2 = new io.reactivex.functions.b() { // from class: in.swiggy.android.widget.instamart.item.kit.helpers.e
                    @Override // io.reactivex.functions.b
                    public final void accept(Object obj2) {
                        int i5 = i4;
                        Function1 function1 = fVar;
                        switch (i5) {
                            case 0:
                                ((b0) function1).invoke(obj2);
                                break;
                            case 1:
                                ((f) function1).invoke(obj2);
                                break;
                            case 2:
                                ((b0) function1).invoke(obj2);
                                break;
                            case 3:
                                ((f) function1).invoke(obj2);
                                break;
                            case 4:
                                ((b0) function1).invoke(obj2);
                                break;
                            default:
                                ((f) function1).invoke(obj2);
                                break;
                        }
                    }
                };
                final b0 b0Var = new b0(19);
                final int i5 = 4;
                io.reactivex.disposables.b bVarSubscribe = jVarObserveOn.subscribe(bVar2, new io.reactivex.functions.b() { // from class: in.swiggy.android.widget.instamart.item.kit.helpers.e
                    @Override // io.reactivex.functions.b
                    public final void accept(Object obj2) {
                        int i6 = i5;
                        Function1 function1 = b0Var;
                        switch (i6) {
                            case 0:
                                ((b0) function1).invoke(obj2);
                                break;
                            case 1:
                                ((f) function1).invoke(obj2);
                                break;
                            case 2:
                                ((b0) function1).invoke(obj2);
                                break;
                            case 3:
                                ((f) function1).invoke(obj2);
                                break;
                            case 4:
                                ((b0) function1).invoke(obj2);
                                break;
                            default:
                                ((f) function1).invoke(obj2);
                                break;
                        }
                    }
                });
                io.reactivex.j jVarObserveOn2 = kVar.f74421h.subscribeOn(sVar).observeOn(io.reactivex.android.schedulers.b.a());
                final int i6 = 2;
                final f fVar2 = new f(iVar, i6);
                final int i7 = 5;
                io.reactivex.functions.b bVar3 = new io.reactivex.functions.b() { // from class: in.swiggy.android.widget.instamart.item.kit.helpers.e
                    @Override // io.reactivex.functions.b
                    public final void accept(Object obj2) {
                        int i8 = i7;
                        Function1 function1 = fVar2;
                        switch (i8) {
                            case 0:
                                ((b0) function1).invoke(obj2);
                                break;
                            case 1:
                                ((f) function1).invoke(obj2);
                                break;
                            case 2:
                                ((b0) function1).invoke(obj2);
                                break;
                            case 3:
                                ((f) function1).invoke(obj2);
                                break;
                            case 4:
                                ((b0) function1).invoke(obj2);
                                break;
                            default:
                                ((f) function1).invoke(obj2);
                                break;
                        }
                    }
                };
                final b0 b0Var2 = new b0(20);
                io.reactivex.disposables.b bVarSubscribe2 = jVarObserveOn2.subscribe(bVar3, new io.reactivex.functions.b() { // from class: in.swiggy.android.widget.instamart.item.kit.helpers.e
                    @Override // io.reactivex.functions.b
                    public final void accept(Object obj2) {
                        int i8 = i3;
                        Function1 function1 = b0Var2;
                        switch (i8) {
                            case 0:
                                ((b0) function1).invoke(obj2);
                                break;
                            case 1:
                                ((f) function1).invoke(obj2);
                                break;
                            case 2:
                                ((b0) function1).invoke(obj2);
                                break;
                            case 3:
                                ((f) function1).invoke(obj2);
                                break;
                            case 4:
                                ((b0) function1).invoke(obj2);
                                break;
                            default:
                                ((f) function1).invoke(obj2);
                                break;
                        }
                    }
                });
                io.reactivex.j jVarObserveOn3 = kVar.f74419f.subscribeOn(sVar).observeOn(io.reactivex.android.schedulers.b.a());
                final f fVar3 = new f(iVar, i3);
                final char c4 = c2 == true ? 1 : 0;
                io.reactivex.functions.b bVar4 = new io.reactivex.functions.b() { // from class: in.swiggy.android.widget.instamart.item.kit.helpers.e
                    @Override // io.reactivex.functions.b
                    public final void accept(Object obj2) {
                        int i8 = c4;
                        Function1 function1 = fVar3;
                        switch (i8) {
                            case 0:
                                ((b0) function1).invoke(obj2);
                                break;
                            case 1:
                                ((f) function1).invoke(obj2);
                                break;
                            case 2:
                                ((b0) function1).invoke(obj2);
                                break;
                            case 3:
                                ((f) function1).invoke(obj2);
                                break;
                            case 4:
                                ((b0) function1).invoke(obj2);
                                break;
                            default:
                                ((f) function1).invoke(obj2);
                                break;
                        }
                    }
                };
                final b0 b0Var3 = new b0(18);
                return a0.j(bVarSubscribe, bVarSubscribe2, jVarObserveOn3.subscribe(bVar4, new io.reactivex.functions.b() { // from class: in.swiggy.android.widget.instamart.item.kit.helpers.e
                    @Override // io.reactivex.functions.b
                    public final void accept(Object obj2) {
                        int i8 = i6;
                        Function1 function1 = b0Var3;
                        switch (i8) {
                            case 0:
                                ((b0) function1).invoke(obj2);
                                break;
                            case 1:
                                ((f) function1).invoke(obj2);
                                break;
                            case 2:
                                ((b0) function1).invoke(obj2);
                                break;
                            case 3:
                                ((f) function1).invoke(obj2);
                                break;
                            case 4:
                                ((b0) function1).invoke(obj2);
                                break;
                            default:
                                ((f) function1).invoke(obj2);
                                break;
                        }
                    }
                }));
        }
    }
}
