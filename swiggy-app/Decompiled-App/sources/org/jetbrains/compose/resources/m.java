package org.jetbrains.compose.resources;

import android.content.res.Configuration;
import androidx.compose.runtime.i0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.i1;

/* JADX INFO: loaded from: classes8.dex */
public final class m {
    public static l a(androidx.compose.runtime.m mVar) {
        DensityQualifier densityQualifier;
        i0 i0Var = (i0) mVar;
        i0Var.j0(1808039825);
        androidx.compose.ui.text.intl.a aVar = (androidx.compose.ui.text.intl.a) androidx.compose.ui.text.intl.c.f8546a.p().f8545a.get(0);
        boolean z = (((Configuration) i0Var.k(AndroidCompositionLocals_androidKt.f7932a)).uiMode & 48) == 32;
        androidx.compose.ui.unit.d dVar = (androidx.compose.ui.unit.d) i0Var.k(i1.f8066h);
        boolean zG = i0Var.g(aVar) | i0Var.h(z) | i0Var.g(dVar);
        Object objU = i0Var.U();
        if (zG || objU == androidx.compose.runtime.l.f6605a) {
            h hVar = new h(aVar.f8543a.getLanguage());
            j jVar = new j(aVar.f8543a.getCountry());
            ThemeQualifier.Companion.getClass();
            ThemeQualifier themeQualifier = z ? ThemeQualifier.DARK : ThemeQualifier.LIGHT;
            c cVar = DensityQualifier.Companion;
            float fL0 = dVar.l0();
            cVar.getClass();
            double d2 = fL0;
            if (d2 <= 0.75d) {
                densityQualifier = DensityQualifier.LDPI;
            } else if (d2 <= 1.0d) {
                densityQualifier = DensityQualifier.MDPI;
            } else if (d2 <= 1.5d) {
                densityQualifier = DensityQualifier.HDPI;
            } else if (d2 <= 2.0d) {
                densityQualifier = DensityQualifier.XHDPI;
            } else {
                densityQualifier = d2 <= 3.0d ? DensityQualifier.XXHDPI : DensityQualifier.XXXHDPI;
            }
            objU = new l(hVar, jVar, themeQualifier, densityQualifier);
            i0Var.t0(objU);
        }
        l lVar = (l) objU;
        i0Var.s(false);
        return lVar;
    }
}
