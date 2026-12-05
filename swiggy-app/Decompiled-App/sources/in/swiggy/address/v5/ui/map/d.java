package in.swiggy.address.v5.ui.map;

import in.swiggy.address.v5.ui.SnapMode;
import in.swiggy.android.dls.compose.tooltip.ArrowDirection;
import in.swiggy.android.dls.compose.tooltip.ArrowPosition;
import in.swiggy.android.tejas.feature.address.model.TowerInfo;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class d implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29154a;
    public final /* synthetic */ in.swiggy.address.v5.actionHandler.a b;

    public /* synthetic */ d(in.swiggy.address.v5.actionHandler.a aVar, int i2) {
        this.f29154a = i2;
        this.b = aVar;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:40:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:41:0x00e2  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String strK;
        in.swiggy.android.tejas.feature.google.googlereversegeocode.model.g location;
        int i2 = this.f29154a;
        str = null;
        String str = null;
        in.swiggy.address.v5.actionHandler.a aVar = this.b;
        switch (i2) {
            case 0:
                if (aVar != null) {
                    in.swiggy.address.v5.e eVar = aVar.f28941a;
                    b bVarN3 = eVar.N3();
                    bVarN3.q("click-select-from-map", bVarN3.d(p0.c()), false);
                    q0 q0Var = eVar.x;
                    ArrowPosition arrowPosition = ArrowPosition.CENTER;
                    ArrowDirection arrowDirection = ArrowDirection.NORTH;
                    in.swiggy.android.dls.compose.tooltip.k kVar = new in.swiggy.android.dls.compose.tooltip.k("Drag this pin to the exact location");
                    kotlin.time.e eVar2 = kotlin.time.f.b;
                    in.swiggy.android.dls.compose.tooltip.i iVar = new in.swiggy.android.dls.compose.tooltip.i(arrowPosition, arrowDirection, kVar, kotlin.time.f.e(com.google.android.play.core.appupdate.b.J0(0, DurationUnit.SECONDS)), null, new in.swiggy.address.v5.a(eVar, 0), 288);
                    q0Var.getClass();
                    q0Var.l(null, iVar);
                    b bVarN4 = eVar.N3();
                    in.swiggy.address.v5.a aVar2 = eVar.A;
                    aVar2.getClass();
                    if (bVarN4.w.f29074g.f29065i) {
                        SnapMode snapMode = SnapMode.SELECT_FROM_MAP;
                        snapMode.getClass();
                        in.swiggy.address.v5.ui.m mVarA = in.swiggy.address.v5.ui.m.a(bVarN4.w, null, null, snapMode, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, false, null, 4087);
                        bVarN4.w = mVarA;
                        in.swiggy.address.v5.ui.m mVarA2 = in.swiggy.address.v5.ui.m.a(mVarA, null, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.address.v5.ui.k.a(mVarA.f29074g, null, null, false, false, null, null, null, null, false, true, true, 383), false, null, 4031);
                        bVarN4.w = mVarA2;
                        aVar2.invoke(mVarA2);
                    }
                }
                return Unit.f87273a;
            case 1:
                if (aVar != null) {
                    in.swiggy.address.v5.e eVar3 = aVar.f28941a;
                    eVar3.N3().g("click-confirm-floaty-info-card", true);
                    int i3 = in.swiggy.address.v5.d.f28970a[eVar3.O3().getEntryPoint().ordinal()];
                    if (i3 == 1 || i3 == 2) {
                        b bVarN5 = eVar3.N3();
                        in.swiggy.address.ui.map.data.c cVar = bVarN5.w.f29074g.f29064h;
                        bVarN5.f29146g.k1(cVar != null ? new TowerInfo(cVar.f28924a, cVar.b) : null);
                        eVar3.K3(new in.swiggy.address.v5.ui.externalNavigation.g(bVarN5.f29146g, eVar3.N3().f29148i, eVar3.N3().o));
                    } else if (i3 == 3) {
                        b bVarN6 = eVar3.N3();
                        bVarN6.f29146g.z0(bVarN6.w.f29074g.f29058a);
                        bVarN6.f29146g.v0(bVarN6.w.f29074g.b);
                        in.swiggy.android.tejas.feature.google.googlereversegeocode.model.b bVarU1 = bVarN6.f29146g.u1();
                        in.swiggy.android.tejas.feature.google.googlereversegeocode.model.e geometry = bVarU1.getGeometry();
                        if (geometry != null && (location = geometry.getLocation()) != null) {
                            location.c(bVarN6.f29146g.getLatitude());
                            location.d(bVarN6.f29146g.getLongitude());
                        }
                        ((in.swiggy.android.repositories.saveablecontexts.f) ((in.swiggy.android.repositories.interfaces.a) eVar3.f28984d.get())).i(bVarU1);
                        String strD = bVarU1.d();
                        if (strD == null) {
                            strK = bVarU1.k();
                            if (strK != null && !StringsKt.T(strK)) {
                                str = strK;
                            }
                            if (str == null) {
                                strD = "";
                            } else {
                                strD = str;
                            }
                        } else {
                            if (StringsKt.T(strD)) {
                                strD = null;
                            }
                            if (strD == null) {
                                strK = bVarU1.k();
                                if (strK != null) {
                                    str = strK;
                                }
                                if (str == null) {
                                    strD = "";
                                } else {
                                    strD = str;
                                }
                            }
                        }
                        String strE = bVarU1.e();
                        if (strE == null) {
                            strE = "";
                        }
                        in.swiggy.koordinates.compass.core.b bVar = eVar3.f28982a;
                        in.swiggy.koordinates.core.e eVar4 = new in.swiggy.koordinates.core.e(bVarU1.g(), bVarU1.h());
                        String strC = bVarU1.c();
                        ((in.swiggy.koordinates.compass.impl.c) bVar).h(eVar4, new in.swiggy.koordinates.compass.core.dataModels.k(strD, strE, strC != null ? strC : "", strD));
                        eVar3.K3(in.swiggy.address.v5.ui.externalNavigation.b.f29047a);
                    } else {
                        if (i3 != 4) {
                            androidx.work.impl.model.p.j();
                            return null;
                        }
                        b bVarN7 = eVar3.N3();
                        in.swiggy.address.ui.map.data.c cVar2 = bVarN7.w.f29074g.f29064h;
                        bVarN7.f29146g.k1(cVar2 != null ? new TowerInfo(cVar2.f28924a, cVar2.b) : null);
                        eVar3.K3(new in.swiggy.address.v5.ui.externalNavigation.d(bVarN7.f29146g, eVar3.N3().f29148i));
                    }
                }
                return Unit.f87273a;
            case 2:
                aVar.f28941a.a4();
                return Unit.f87273a;
            default:
                aVar.f28941a.a4();
                return Unit.f87273a;
        }
    }
}
