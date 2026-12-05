package in.swiggy.android.mndutils.interfaces;

import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.mndutils.enums.L1BottomBarState;

/* JADX INFO: loaded from: classes.dex */
public interface x {
    in.swiggy.android.bottombar.e A0(BusinessLine businessLine);

    L1BottomBarState D(BusinessLine businessLine);

    void O0(int i2, BusinessLine businessLine, boolean z);

    void R(String str, boolean z);

    void Y(L1BottomBarState l1BottomBarState, BusinessLine businessLine);

    void s0(in.swiggy.android.bottombar.e eVar, BusinessLine businessLine, in.swiggy.android.compose.search.result.filters.v vVar);
}
