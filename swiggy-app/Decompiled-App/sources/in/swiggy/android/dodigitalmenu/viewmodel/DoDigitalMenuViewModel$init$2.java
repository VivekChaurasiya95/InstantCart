package in.swiggy.android.dodigitalmenu.viewmodel;

import androidx.databinding.ObservableArrayList;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class DoDigitalMenuViewModel$init$2 extends FunctionReferenceImpl implements Function1<ListingCardEntity<?>, Unit> {
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2;
        ListingCardEntity listingCardEntity = (ListingCardEntity) obj;
        listingCardEntity.getClass();
        e0 e0Var = (e0) this.receiver;
        ObservableArrayList observableArrayList = e0Var.J;
        if (listingCardEntity instanceof in.swiggy.android.tejas.feature.menu.nestedCategory.model.e) {
            Iterator it = observableArrayList.iterator();
            int i3 = 0;
            int i4 = 0;
            while (true) {
                i2 = -1;
                if (!it.hasNext()) {
                    i4 = -1;
                    break;
                }
                in.swiggy.android.mvvm.base.a aVar = (in.swiggy.android.mvvm.base.a) it.next();
                if ((aVar instanceof in.swiggy.android.menu.category.m) && ((in.swiggy.android.menu.category.m) aVar).f55713e == listingCardEntity) {
                    break;
                }
                i4++;
            }
            if (i4 >= 0) {
                Object obj2 = observableArrayList.get(i4);
                in.swiggy.android.menu.category.m mVar = obj2 instanceof in.swiggy.android.menu.category.m ? (in.swiggy.android.menu.category.m) obj2 : null;
                if (mVar != null) {
                    ArrayList arrayList = mVar.f55714f;
                    if (!arrayList.isEmpty()) {
                        int size = observableArrayList.size();
                        if (mVar.r.b) {
                            int i5 = i4 + 1;
                            if (CollectionsKt.W(i5, observableArrayList) != CollectionsKt.firstOrNull(arrayList)) {
                                observableArrayList.addAll(i5, arrayList);
                            }
                        } else {
                            int i6 = i4 + 1;
                            if (CollectionsKt.W(i6, observableArrayList) == CollectionsKt.firstOrNull(arrayList)) {
                                Iterator it2 = observableArrayList.iterator();
                                int i7 = 0;
                                while (it2.hasNext()) {
                                    if (((in.swiggy.android.mvvm.base.a) it2.next()) instanceof in.swiggy.android.dish.crosssell.d) {
                                        i2 = i7;
                                        break;
                                    }
                                    i7++;
                                }
                                if (i2 > 0) {
                                    in.swiggy.android.mvvm.base.a aVar2 = (in.swiggy.android.mvvm.base.a) observableArrayList.get(i2 - 1);
                                    if (!arrayList.isEmpty()) {
                                        Iterator it3 = arrayList.iterator();
                                        while (it3.hasNext()) {
                                            if (((in.swiggy.android.mvvm.base.a) it3.next()) == aVar2) {
                                                in.swiggy.android.dodigitalmenu.usecase.f fVar = e0Var.n;
                                                b0 b0Var = (b0) e0Var.h2.getF87262a();
                                                fVar.getClass();
                                                b0Var.getClass();
                                                fVar.f(b0Var);
                                                break;
                                            }
                                        }
                                    }
                                }
                                int i8 = i6;
                                while (i8 < observableArrayList.size() && i3 < arrayList.size() && observableArrayList.get(i8) == arrayList.get(i3)) {
                                    i3++;
                                    i8++;
                                }
                                if (i8 > i6) {
                                    observableArrayList.subList(i6, i8).clear();
                                }
                            }
                        }
                        int size2 = observableArrayList.size() - size;
                        if (size2 != 0) {
                            e0.W4(e0Var.g1, new in.swiggy.android.commonsui.ui.binding.i(i4, size2, 3));
                            e0.W4(e0Var.y1, new in.swiggy.android.commonsui.ui.binding.i(i4, size2, 4));
                            in.swiggy.android.commonsui.analytics.d dVar = (in.swiggy.android.commonsui.analytics.d) e0Var.l2.getF87262a();
                            if (dVar != null) {
                                dVar.f32108h = observableArrayList.size();
                            }
                            e0Var.D4();
                        }
                    }
                }
            }
        }
        return Unit.f87273a;
    }
}
