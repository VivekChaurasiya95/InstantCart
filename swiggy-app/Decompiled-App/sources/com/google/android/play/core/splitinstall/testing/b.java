package com.google.android.play.core.splitinstall.testing;

import com.google.android.play.core.appupdate.internal.l;
import java.util.HashMap;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final l f22849c = new l("LocalTestingConfigParser", 1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final XmlPullParser f22850a;
    public final in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a b;

    public b(XmlPullParser xmlPullParser) {
        this.f22850a = xmlPullParser;
        c cVar = c.f22851c;
        in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a aVar = new in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a();
        aVar.b = new HashMap();
        this.b = aVar;
    }

    public final void a(String str, g gVar) {
        while (true) {
            XmlPullParser xmlPullParser = this.f22850a;
            int next = xmlPullParser.next();
            if (next == 3 || next == 1) {
                return;
            }
            if (xmlPullParser.getEventType() == 2) {
                if (!xmlPullParser.getName().equals(str)) {
                    throw new XmlPullParserException(androidx.camera.camera2.internal.l.q("Expected '", str, "' tag but found '", xmlPullParser.getName(), "'."), xmlPullParser, null);
                }
                gVar.mo236zza();
            }
        }
    }
}
