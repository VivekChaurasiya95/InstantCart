package androidx.compose.foundation.text.contextmenu.modifier;

import androidx.collection.j0;
import androidx.collection.l0;
import androidx.compose.foundation.o1;
import androidx.compose.ui.node.b2;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public abstract class m {
    public static final androidx.compose.foundation.text.contextmenu.data.c a(androidx.compose.ui.node.i iVar) {
        androidx.compose.foundation.text.contextmenu.data.f fVar;
        androidx.compose.foundation.text.contextmenu.builder.a aVar = new androidx.compose.foundation.text.contextmenu.builder.a();
        final TextContextMenuModifierKt$collectTextContextMenuData$1$1 textContextMenuModifierKt$collectTextContextMenuData$1$1 = new TextContextMenuModifierKt$collectTextContextMenuData$1$1(1, aVar, androidx.compose.foundation.text.contextmenu.builder.a.class, "addFilter", "addFilter$foundation(Lkotlin/jvm/functions/Function1;)V", 0);
        final o1 o1Var = new o1(aVar, 13);
        androidx.compose.ui.node.k.l(iVar, f.f4662a, new Function1() { // from class: androidx.compose.foundation.text.contextmenu.modifier.l
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                b2 b2Var = (b2) obj;
                if (b2Var instanceof a) {
                    o1Var.invoke(((a) b2Var).o);
                } else {
                    if (!(b2Var instanceof e)) {
                        defpackage.e.f("TextContextMenuDataNode.TraverseKey key must only be attached to instances of TextContextMenuDataNode.");
                        return null;
                    }
                    ((TextContextMenuModifierKt$collectTextContextMenuData$1$1) textContextMenuModifierKt$collectTextContextMenuData$1$1).invoke(((e) b2Var).o);
                }
                return Boolean.TRUE;
            }
        });
        l0 l0Var = new l0();
        l0 l0Var2 = aVar.f4583a;
        Object[] objArr = l0Var2.f2162a;
        int i2 = l0Var2.b;
        int i3 = 0;
        boolean z = true;
        androidx.compose.foundation.text.contextmenu.data.b bVar = null;
        while (true) {
            fVar = androidx.compose.foundation.text.contextmenu.data.f.b;
            if (i3 >= i2) {
                break;
            }
            androidx.compose.foundation.text.contextmenu.data.b bVar2 = (androidx.compose.foundation.text.contextmenu.data.b) objArr[i3];
            if (!z || bVar2 != fVar) {
                if (bVar2 == fVar && bVar == fVar) {
                    z = false;
                } else {
                    if (bVar2 != fVar) {
                        l0 l0Var3 = aVar.b;
                        Object[] objArr2 = l0Var3.f2162a;
                        int i4 = l0Var3.b;
                        int i5 = 0;
                        while (true) {
                            if (i5 < i4) {
                                if (((Boolean) ((Function1) objArr2[i5]).invoke(bVar2)).booleanValue()) {
                                    i5++;
                                } else {
                                    z = false;
                                }
                            }
                        }
                    }
                    l0Var.a(bVar2);
                    z = false;
                    bVar = bVar2;
                }
            }
            i3++;
        }
        if (((androidx.compose.foundation.text.contextmenu.data.b) (l0Var.h() ? null : l0Var.f2162a[l0Var.b - 1])) == fVar) {
            l0Var.k(l0Var.b - 1);
        }
        j0 j0Var = l0Var.f2163c;
        if (j0Var == null) {
            j0Var = new j0(l0Var);
            l0Var.f2163c = j0Var;
        }
        return new androidx.compose.foundation.text.contextmenu.data.c(j0Var);
    }

    public static final androidx.compose.ui.q b(androidx.compose.ui.q qVar, Function1 function1) {
        return qVar.then(new d(function1));
    }
}
