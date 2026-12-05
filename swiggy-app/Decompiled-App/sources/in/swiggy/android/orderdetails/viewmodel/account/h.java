package in.swiggy.android.orderdetails.viewmodel.account;

import androidx.databinding.ObservableArrayList;
import in.swiggy.android.tejas.oldapi.models.help.m;
import in.swiggy.android.tejas.oldapi.network.responses.n;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class h implements in.swiggy.android.tejas.oldapi.d, io.reactivex.functions.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f61211a;
    public final /* synthetic */ l b;

    public /* synthetic */ h(l lVar, int i2) {
        this.f61211a = i2;
        this.b = lVar;
    }

    @Override // io.reactivex.functions.b
    public void accept(Object obj) {
        this.b.o4(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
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
    @Override // in.swiggy.android.tejas.oldapi.d
    public void g(Object obj) {
        int i2 = this.f61211a;
        int size = 0;
        l lVar = this.b;
        n nVar = (n) obj;
        switch (i2) {
            case 0:
                lVar.o4(false);
                return;
            default:
                lVar.o4(false);
                m mVar = nVar.profile;
                in.swiggy.android.tejas.oldapi.models.help.k kVar = (in.swiggy.android.tejas.oldapi.models.help.k) nVar.data;
                mVar.getClass();
                kVar.getClass();
                ObservableArrayList observableArrayList = lVar.H;
                ArrayList arrayList = new ArrayList();
                if (kVar.conversations.data.size() > 0) {
                    arrayList.add(new in.swiggy.android.orderdetails.viewmodel.g(lVar.Y3().getString(in.swiggy.android.orderdetails.i.all_conversations_thread), null, 2));
                }
                int size2 = kVar.conversations.data.size();
                int i3 = 0;
                while (i3 < size2) {
                    in.swiggy.android.tejas.oldapi.models.help.b bVar = kVar.conversations.data.get(i3);
                    bVar.getClass();
                    in.swiggy.android.orderdetails.viewmodel.a aVar = new in.swiggy.android.orderdetails.viewmodel.a(bVar, mVar, lVar.E, i3);
                    dagger.b bVar2 = lVar.P;
                    if (bVar2 == null) {
                        Intrinsics.l("conversationItemViewModelMembersInjector");
                        throw null;
                    }
                    bVar2.injectMembers(aVar);
                    arrayList.add(aVar);
                    i3++;
                    if (i3 < kVar.conversations.data.size()) {
                        arrayList.add(new in.swiggy.android.orderdetails.viewmodel.e());
                    }
                }
                Iterator it = observableArrayList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        size = -1;
                    } else if (!(((in.swiggy.android.mvvm.base.a) it.next()) instanceof in.swiggy.android.orderdetails.viewmodel.d)) {
                        size++;
                    }
                }
                if (size < 0) {
                    size = observableArrayList.size();
                }
                observableArrayList.addAll(size, arrayList);
                if (kVar.conversations.data.size() > 0) {
                    lVar.I.f(true);
                    return;
                }
                return;
        }
    }
}
