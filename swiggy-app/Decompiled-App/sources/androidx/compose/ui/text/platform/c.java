package androidx.compose.ui.text.platform;

import android.database.sqlite.SQLiteCursor;
import android.database.sqlite.SQLiteCursorDriver;
import android.database.sqlite.SQLiteQuery;
import android.graphics.Typeface;
import androidx.compose.ui.text.font.g0;
import androidx.compose.ui.text.font.h0;
import androidx.compose.ui.text.font.p;
import androidx.compose.ui.text.font.q;
import androidx.compose.ui.text.font.t;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements kotlin.jvm.functions.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8568a;
    public final /* synthetic */ Object b;

    public /* synthetic */ c(Object obj, int i2) {
        this.f8568a = i2;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.d
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        int i2 = this.f8568a;
        Object obj5 = this.b;
        switch (i2) {
            case 0:
                d dVar = (d) obj5;
                h0 h0VarB = ((androidx.compose.ui.text.font.k) dVar.f8572e).b((androidx.compose.ui.text.font.i) obj, (t) obj2, ((p) obj3).f8446a, ((q) obj4).f8447a);
                if (h0VarB instanceof g0) {
                    Object obj6 = ((g0) h0VarB).f8429a;
                    obj6.getClass();
                    return (Typeface) obj6;
                }
                org.jose4j.jwa.e eVar = new org.jose4j.jwa.e(h0VarB, dVar.f8577j);
                dVar.f8577j = eVar;
                return eVar.t();
            default:
                SQLiteQuery sQLiteQuery = (SQLiteQuery) obj4;
                sQLiteQuery.getClass();
                ((androidx.sqlite.db.f) obj5).e(new androidx.sqlite.db.framework.g(sQLiteQuery));
                return new SQLiteCursor((SQLiteCursorDriver) obj2, (String) obj3, sQLiteQuery);
        }
    }
}
