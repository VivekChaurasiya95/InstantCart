package in.swiggy.android.commonapp_kit.feature.header.location;

import in.swiggy.android.commons.utils.imageutil.BusinessLine;

/* JADX INFO: loaded from: classes4.dex */
public interface a {
    static /* synthetic */ void a(a aVar, boolean z, BusinessLine businessLine, int i2) {
        if ((i2 & 1) != 0) {
            z = false;
        }
        if ((i2 & 2) != 0) {
            businessLine = BusinessLine.Food;
        }
        aVar.b(z, businessLine);
    }

    void b(boolean z, BusinessLine businessLine);
}
