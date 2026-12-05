package in.swiggy.android.compose.screen.host;

import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes5.dex */
public final class g1 implements kotlinx.coroutines.flow.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34948a;
    public final /* synthetic */ kotlinx.coroutines.flow.h b;

    public /* synthetic */ g1(kotlinx.coroutines.flow.h hVar, int i2) {
        this.f34948a = i2;
        this.b = hVar;
    }

    /* JADX WARN: Code duplicated, block: B:111:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:127:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:27:0x005f  */
    /* JADX WARN: Code duplicated, block: B:43:0x009d  */
    /* JADX WARN: Code duplicated, block: B:59:0x00db  */
    /* JADX WARN: Code duplicated, block: B:75:0x012c  */
    /* JADX WARN: Code duplicated, block: B:93:0x016d  */
    /* JADX WARN: Code duplicated, block: B:9:0x001e  */
    @Override // kotlinx.coroutines.flow.h
    public final Object emit(Object obj, kotlin.coroutines.d dVar) {
        ComposeCollectionViewModel$special$$inlined$map$1$2$1 composeCollectionViewModel$special$$inlined$map$1$2$1;
        LandingCollectionNavEntry$Content$17$1$invokeSuspend$$inlined$map$1$2$1 landingCollectionNavEntry$Content$17$1$invokeSuspend$$inlined$map$1$2$1;
        LandingCollectionScreenKt$LandingCollectionScreen$3$1$invokeSuspend$$inlined$filter$1$2$1 landingCollectionScreenKt$LandingCollectionScreen$3$1$invokeSuspend$$inlined$filter$1$2$1;
        MenuComposeScreenKt$MenuWidgetList$9$1$invokeSuspend$$inlined$filter$1$2$1 menuComposeScreenKt$MenuWidgetList$9$1$invokeSuspend$$inlined$filter$1$2$1;
        MenuComposeViewModel$special$$inlined$map$1$2$1 menuComposeViewModel$special$$inlined$map$1$2$1;
        MenuModelHelpersKt$withDishDividerSuppressed$$inlined$map$1$2$1 menuModelHelpersKt$withDishDividerSuppressed$$inlined$map$1$2$1;
        MenuModelHelpersKt$withGridBottomDividerSuppressed$$inlined$map$1$2$1 menuModelHelpersKt$withGridBottomDividerSuppressed$$inlined$map$1$2$1;
        MenuSearchUiKt$MenuSearchResultList$2$1$invokeSuspend$$inlined$filter$1$2$1 menuSearchUiKt$MenuSearchResultList$2$1$invokeSuspend$$inlined$filter$1$2$1;
        int i2 = this.f34948a;
        kotlinx.coroutines.flow.h hVar = this.b;
        switch (i2) {
            case 0:
                if (dVar instanceof ComposeCollectionViewModel$special$$inlined$map$1$2$1) {
                    composeCollectionViewModel$special$$inlined$map$1$2$1 = (ComposeCollectionViewModel$special$$inlined$map$1$2$1) dVar;
                    int i3 = composeCollectionViewModel$special$$inlined$map$1$2$1.b;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        composeCollectionViewModel$special$$inlined$map$1$2$1.b = i3 - Integer.MIN_VALUE;
                    } else {
                        composeCollectionViewModel$special$$inlined$map$1$2$1 = new ComposeCollectionViewModel$special$$inlined$map$1$2$1(this, dVar);
                    }
                } else {
                    composeCollectionViewModel$special$$inlined$map$1$2$1 = new ComposeCollectionViewModel$special$$inlined$map$1$2$1(this, dVar);
                }
                Object obj2 = composeCollectionViewModel$special$$inlined$map$1$2$1.f33878a;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i4 = composeCollectionViewModel$special$$inlined$map$1$2$1.b;
                if (i4 == 0) {
                    kotlin.l.b(obj2);
                    in.swiggy.koordinates.core.e eVar = ((in.swiggy.koordinates.compass.core.dataModels.j) obj).f84864a;
                    composeCollectionViewModel$special$$inlined$map$1$2$1.b = 1;
                    if (hVar.emit(eVar, composeCollectionViewModel$special$$inlined$map$1$2$1) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i4 != 1) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kotlin.l.b(obj2);
                }
                return Unit.f87273a;
            case 1:
                if (dVar instanceof LandingCollectionNavEntry$Content$17$1$invokeSuspend$$inlined$map$1$2$1) {
                    landingCollectionNavEntry$Content$17$1$invokeSuspend$$inlined$map$1$2$1 = (LandingCollectionNavEntry$Content$17$1$invokeSuspend$$inlined$map$1$2$1) dVar;
                    int i5 = landingCollectionNavEntry$Content$17$1$invokeSuspend$$inlined$map$1$2$1.b;
                    if ((i5 & Integer.MIN_VALUE) != 0) {
                        landingCollectionNavEntry$Content$17$1$invokeSuspend$$inlined$map$1$2$1.b = i5 - Integer.MIN_VALUE;
                    } else {
                        landingCollectionNavEntry$Content$17$1$invokeSuspend$$inlined$map$1$2$1 = new LandingCollectionNavEntry$Content$17$1$invokeSuspend$$inlined$map$1$2$1(this, dVar);
                    }
                } else {
                    landingCollectionNavEntry$Content$17$1$invokeSuspend$$inlined$map$1$2$1 = new LandingCollectionNavEntry$Content$17$1$invokeSuspend$$inlined$map$1$2$1(this, dVar);
                }
                Object obj3 = landingCollectionNavEntry$Content$17$1$invokeSuspend$$inlined$map$1$2$1.f34017a;
                CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i6 = landingCollectionNavEntry$Content$17$1$invokeSuspend$$inlined$map$1$2$1.b;
                if (i6 == 0) {
                    kotlin.l.b(obj3);
                    Boolean boolValueOf = Boolean.valueOf(((z0) obj).b);
                    landingCollectionNavEntry$Content$17$1$invokeSuspend$$inlined$map$1$2$1.b = 1;
                    if (hVar.emit(boolValueOf, landingCollectionNavEntry$Content$17$1$invokeSuspend$$inlined$map$1$2$1) == coroutineSingletons2) {
                        return coroutineSingletons2;
                    }
                } else {
                    if (i6 != 1) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kotlin.l.b(obj3);
                }
                return Unit.f87273a;
            case 2:
                if (dVar instanceof LandingCollectionScreenKt$LandingCollectionScreen$3$1$invokeSuspend$$inlined$filter$1$2$1) {
                    landingCollectionScreenKt$LandingCollectionScreen$3$1$invokeSuspend$$inlined$filter$1$2$1 = (LandingCollectionScreenKt$LandingCollectionScreen$3$1$invokeSuspend$$inlined$filter$1$2$1) dVar;
                    int i7 = landingCollectionScreenKt$LandingCollectionScreen$3$1$invokeSuspend$$inlined$filter$1$2$1.b;
                    if ((i7 & Integer.MIN_VALUE) != 0) {
                        landingCollectionScreenKt$LandingCollectionScreen$3$1$invokeSuspend$$inlined$filter$1$2$1.b = i7 - Integer.MIN_VALUE;
                    } else {
                        landingCollectionScreenKt$LandingCollectionScreen$3$1$invokeSuspend$$inlined$filter$1$2$1 = new LandingCollectionScreenKt$LandingCollectionScreen$3$1$invokeSuspend$$inlined$filter$1$2$1(this, dVar);
                    }
                } else {
                    landingCollectionScreenKt$LandingCollectionScreen$3$1$invokeSuspend$$inlined$filter$1$2$1 = new LandingCollectionScreenKt$LandingCollectionScreen$3$1$invokeSuspend$$inlined$filter$1$2$1(this, dVar);
                }
                Object obj4 = landingCollectionScreenKt$LandingCollectionScreen$3$1$invokeSuspend$$inlined$filter$1$2$1.f34058a;
                CoroutineSingletons coroutineSingletons3 = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i8 = landingCollectionScreenKt$LandingCollectionScreen$3$1$invokeSuspend$$inlined$filter$1$2$1.b;
                if (i8 == 0) {
                    kotlin.l.b(obj4);
                    if (((Boolean) obj).booleanValue()) {
                        landingCollectionScreenKt$LandingCollectionScreen$3$1$invokeSuspend$$inlined$filter$1$2$1.b = 1;
                        if (hVar.emit(obj, landingCollectionScreenKt$LandingCollectionScreen$3$1$invokeSuspend$$inlined$filter$1$2$1) == coroutineSingletons3) {
                            return coroutineSingletons3;
                        }
                    }
                } else {
                    if (i8 != 1) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kotlin.l.b(obj4);
                }
                return Unit.f87273a;
            case 3:
                if (dVar instanceof MenuComposeScreenKt$MenuWidgetList$9$1$invokeSuspend$$inlined$filter$1$2$1) {
                    menuComposeScreenKt$MenuWidgetList$9$1$invokeSuspend$$inlined$filter$1$2$1 = (MenuComposeScreenKt$MenuWidgetList$9$1$invokeSuspend$$inlined$filter$1$2$1) dVar;
                    int i9 = menuComposeScreenKt$MenuWidgetList$9$1$invokeSuspend$$inlined$filter$1$2$1.b;
                    if ((i9 & Integer.MIN_VALUE) != 0) {
                        menuComposeScreenKt$MenuWidgetList$9$1$invokeSuspend$$inlined$filter$1$2$1.b = i9 - Integer.MIN_VALUE;
                    } else {
                        menuComposeScreenKt$MenuWidgetList$9$1$invokeSuspend$$inlined$filter$1$2$1 = new MenuComposeScreenKt$MenuWidgetList$9$1$invokeSuspend$$inlined$filter$1$2$1(this, dVar);
                    }
                } else {
                    menuComposeScreenKt$MenuWidgetList$9$1$invokeSuspend$$inlined$filter$1$2$1 = new MenuComposeScreenKt$MenuWidgetList$9$1$invokeSuspend$$inlined$filter$1$2$1(this, dVar);
                }
                Object obj5 = menuComposeScreenKt$MenuWidgetList$9$1$invokeSuspend$$inlined$filter$1$2$1.f34339a;
                CoroutineSingletons coroutineSingletons4 = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = menuComposeScreenKt$MenuWidgetList$9$1$invokeSuspend$$inlined$filter$1$2$1.b;
                if (i10 == 0) {
                    kotlin.l.b(obj5);
                    if (((Boolean) obj).booleanValue()) {
                        menuComposeScreenKt$MenuWidgetList$9$1$invokeSuspend$$inlined$filter$1$2$1.b = 1;
                        if (hVar.emit(obj, menuComposeScreenKt$MenuWidgetList$9$1$invokeSuspend$$inlined$filter$1$2$1) == coroutineSingletons4) {
                            return coroutineSingletons4;
                        }
                    }
                } else {
                    if (i10 != 1) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kotlin.l.b(obj5);
                }
                return Unit.f87273a;
            case 4:
                if (dVar instanceof MenuComposeViewModel$special$$inlined$map$1$2$1) {
                    menuComposeViewModel$special$$inlined$map$1$2$1 = (MenuComposeViewModel$special$$inlined$map$1$2$1) dVar;
                    int i11 = menuComposeViewModel$special$$inlined$map$1$2$1.b;
                    if ((i11 & Integer.MIN_VALUE) != 0) {
                        menuComposeViewModel$special$$inlined$map$1$2$1.b = i11 - Integer.MIN_VALUE;
                    } else {
                        menuComposeViewModel$special$$inlined$map$1$2$1 = new MenuComposeViewModel$special$$inlined$map$1$2$1(this, dVar);
                    }
                } else {
                    menuComposeViewModel$special$$inlined$map$1$2$1 = new MenuComposeViewModel$special$$inlined$map$1$2$1(this, dVar);
                }
                Object obj6 = menuComposeViewModel$special$$inlined$map$1$2$1.f34402a;
                CoroutineSingletons coroutineSingletons5 = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i12 = menuComposeViewModel$special$$inlined$map$1$2$1.b;
                if (i12 == 0) {
                    kotlin.l.b(obj6);
                    m8 m8Var = (m8) obj;
                    m8Var.getClass();
                    d8 d8Var = new d8(m8Var.f35245e, m8Var.f35246f, !m8Var.f35242a.isEmpty(), m8Var.f35243c);
                    menuComposeViewModel$special$$inlined$map$1$2$1.b = 1;
                    if (hVar.emit(d8Var, menuComposeViewModel$special$$inlined$map$1$2$1) == coroutineSingletons5) {
                        return coroutineSingletons5;
                    }
                } else {
                    if (i12 != 1) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kotlin.l.b(obj6);
                }
                return Unit.f87273a;
            case 5:
                if (dVar instanceof MenuModelHelpersKt$withDishDividerSuppressed$$inlined$map$1$2$1) {
                    menuModelHelpersKt$withDishDividerSuppressed$$inlined$map$1$2$1 = (MenuModelHelpersKt$withDishDividerSuppressed$$inlined$map$1$2$1) dVar;
                    int i13 = menuModelHelpersKt$withDishDividerSuppressed$$inlined$map$1$2$1.b;
                    if ((i13 & Integer.MIN_VALUE) != 0) {
                        menuModelHelpersKt$withDishDividerSuppressed$$inlined$map$1$2$1.b = i13 - Integer.MIN_VALUE;
                    } else {
                        menuModelHelpersKt$withDishDividerSuppressed$$inlined$map$1$2$1 = new MenuModelHelpersKt$withDishDividerSuppressed$$inlined$map$1$2$1(this, dVar);
                    }
                } else {
                    menuModelHelpersKt$withDishDividerSuppressed$$inlined$map$1$2$1 = new MenuModelHelpersKt$withDishDividerSuppressed$$inlined$map$1$2$1(this, dVar);
                }
                Object obj7 = menuModelHelpersKt$withDishDividerSuppressed$$inlined$map$1$2$1.f34465a;
                CoroutineSingletons coroutineSingletons6 = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i14 = menuModelHelpersKt$withDishDividerSuppressed$$inlined$map$1$2$1.b;
                if (i14 == 0) {
                    kotlin.l.b(obj7);
                    in.swiggy.android.widget.compose.kit.c2 c2VarM = s0.M((in.swiggy.android.widget.compose.kit.c2) obj);
                    menuModelHelpersKt$withDishDividerSuppressed$$inlined$map$1$2$1.b = 1;
                    if (hVar.emit(c2VarM, menuModelHelpersKt$withDishDividerSuppressed$$inlined$map$1$2$1) == coroutineSingletons6) {
                        return coroutineSingletons6;
                    }
                } else {
                    if (i14 != 1) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kotlin.l.b(obj7);
                }
                return Unit.f87273a;
            case 6:
                if (dVar instanceof MenuModelHelpersKt$withGridBottomDividerSuppressed$$inlined$map$1$2$1) {
                    menuModelHelpersKt$withGridBottomDividerSuppressed$$inlined$map$1$2$1 = (MenuModelHelpersKt$withGridBottomDividerSuppressed$$inlined$map$1$2$1) dVar;
                    int i15 = menuModelHelpersKt$withGridBottomDividerSuppressed$$inlined$map$1$2$1.b;
                    if ((i15 & Integer.MIN_VALUE) != 0) {
                        menuModelHelpersKt$withGridBottomDividerSuppressed$$inlined$map$1$2$1.b = i15 - Integer.MIN_VALUE;
                    } else {
                        menuModelHelpersKt$withGridBottomDividerSuppressed$$inlined$map$1$2$1 = new MenuModelHelpersKt$withGridBottomDividerSuppressed$$inlined$map$1$2$1(this, dVar);
                    }
                } else {
                    menuModelHelpersKt$withGridBottomDividerSuppressed$$inlined$map$1$2$1 = new MenuModelHelpersKt$withGridBottomDividerSuppressed$$inlined$map$1$2$1(this, dVar);
                }
                Object obj8 = menuModelHelpersKt$withGridBottomDividerSuppressed$$inlined$map$1$2$1.f34467a;
                CoroutineSingletons coroutineSingletons7 = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i16 = menuModelHelpersKt$withGridBottomDividerSuppressed$$inlined$map$1$2$1.b;
                if (i16 == 0) {
                    kotlin.l.b(obj8);
                    in.swiggy.android.widget.compose.kit.c2 c2VarN = s0.N((in.swiggy.android.widget.compose.kit.c2) obj);
                    menuModelHelpersKt$withGridBottomDividerSuppressed$$inlined$map$1$2$1.b = 1;
                    if (hVar.emit(c2VarN, menuModelHelpersKt$withGridBottomDividerSuppressed$$inlined$map$1$2$1) == coroutineSingletons7) {
                        return coroutineSingletons7;
                    }
                } else {
                    if (i16 != 1) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kotlin.l.b(obj8);
                }
                return Unit.f87273a;
            default:
                if (dVar instanceof MenuSearchUiKt$MenuSearchResultList$2$1$invokeSuspend$$inlined$filter$1$2$1) {
                    menuSearchUiKt$MenuSearchResultList$2$1$invokeSuspend$$inlined$filter$1$2$1 = (MenuSearchUiKt$MenuSearchResultList$2$1$invokeSuspend$$inlined$filter$1$2$1) dVar;
                    int i17 = menuSearchUiKt$MenuSearchResultList$2$1$invokeSuspend$$inlined$filter$1$2$1.b;
                    if ((i17 & Integer.MIN_VALUE) != 0) {
                        menuSearchUiKt$MenuSearchResultList$2$1$invokeSuspend$$inlined$filter$1$2$1.b = i17 - Integer.MIN_VALUE;
                    } else {
                        menuSearchUiKt$MenuSearchResultList$2$1$invokeSuspend$$inlined$filter$1$2$1 = new MenuSearchUiKt$MenuSearchResultList$2$1$invokeSuspend$$inlined$filter$1$2$1(this, dVar);
                    }
                } else {
                    menuSearchUiKt$MenuSearchResultList$2$1$invokeSuspend$$inlined$filter$1$2$1 = new MenuSearchUiKt$MenuSearchResultList$2$1$invokeSuspend$$inlined$filter$1$2$1(this, dVar);
                }
                Object obj9 = menuSearchUiKt$MenuSearchResultList$2$1$invokeSuspend$$inlined$filter$1$2$1.f34531a;
                CoroutineSingletons coroutineSingletons8 = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i18 = menuSearchUiKt$MenuSearchResultList$2$1$invokeSuspend$$inlined$filter$1$2$1.b;
                if (i18 == 0) {
                    kotlin.l.b(obj9);
                    if (((Boolean) obj).booleanValue()) {
                        menuSearchUiKt$MenuSearchResultList$2$1$invokeSuspend$$inlined$filter$1$2$1.b = 1;
                        if (hVar.emit(obj, menuSearchUiKt$MenuSearchResultList$2$1$invokeSuspend$$inlined$filter$1$2$1) == coroutineSingletons8) {
                            return coroutineSingletons8;
                        }
                    }
                } else {
                    if (i18 != 1) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kotlin.l.b(obj9);
                }
                return Unit.f87273a;
        }
    }
}
