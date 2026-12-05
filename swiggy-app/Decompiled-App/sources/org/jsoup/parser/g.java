package org.jsoup.parser;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.agent.android.util.Constants;
import com.payu.threeDS2.constants.PayU3DS2Constants;
import in.juspay.hyper.constants.LogSubCategory;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.CardContainer;
import in.swiggy.android.tejas.oldapi.models.order.t;
import java.util.HashMap;

/* JADX INFO: loaded from: classes8.dex */
public final class g implements Cloneable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final HashMap f90319j = new HashMap();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final String[] f90320k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final String[] f90321l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final String[] f90322m;
    public static final String[] n;
    public static final String[] o;
    public static final String[] p;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f90323a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f90324c = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f90325d = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f90326e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f90327f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f90328g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f90329h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f90330i = false;

    static {
        String[] strArr = {"html", "head", Constants.SessionReplay.OFFLINE_KEY_BODY, "frameset", "script", "noscript", ComposeSessionReplayConstants.CSS.STYLE, "meta", "link", EntityTileTextContainer.TITLE, "frame", "noframes", "section", "nav", "aside", "hgroup", "header", "footer", "p", "h1", "h2", "h3", "h4", "h5", "h6", "ul", "ol", "pre", "div", "blockquote", "hr", "address", "figure", "figcaption", "form", "fieldset", "ins", "del", "dl", "dt", "dd", "li", "table", "caption", "thead", "tfoot", "tbody", "colgroup", "col", "tr", "th", "td", CardContainer.SubTypes.SUBTYPE_MEDIA_VIDEO, "audio", "canvas", "details", "menu", "plaintext", "template", "article", "main", "svg", "math", ComposeSessionReplayConstants.CSS.CENTER};
        f90320k = new String[]{"object", "base", "font", "tt", "i", "b", "u", "big", "small", "em", "strong", "dfn", "code", "samp", "kbd", "var", "cite", "abbr", "time", "acronym", "mark", "ruby", "rt", "rp", "a", "img", "br", "wbr", "map", "q", "sub", "sup", "bdo", "iframe", "embed", "span", "input", "select", "textarea", com.google.firebase.messaging.Constants.ScionAnalytics.PARAM_LABEL, "button", "optgroup", "option", "legend", "datalist", "keygen", "output", "progress", "meter", EntityTileTextContainer.AREA, "param", "source", "track", t.TYPE_SUMMARY, PayU3DS2Constants.COMMAND, LogSubCategory.Context.DEVICE, EntityTileTextContainer.AREA, "basefont", "bgsound", "menuitem", "param", "source", "track", "data", "bdi", "s"};
        f90321l = new String[]{"meta", "link", "base", "frame", "img", "br", "wbr", "embed", "hr", "input", "keygen", "col", PayU3DS2Constants.COMMAND, LogSubCategory.Context.DEVICE, EntityTileTextContainer.AREA, "basefont", "bgsound", "menuitem", "param", "source", "track"};
        f90322m = new String[]{EntityTileTextContainer.TITLE, "a", "p", "h1", "h2", "h3", "h4", "h5", "h6", "pre", "address", "li", "th", "td", "script", ComposeSessionReplayConstants.CSS.STYLE, "ins", "del", "s"};
        n = new String[]{"pre", "plaintext", EntityTileTextContainer.TITLE, "textarea"};
        o = new String[]{"button", "fieldset", "input", "keygen", "object", "output", "select", "textarea"};
        p = new String[]{"input", "keygen", "object", "select", "textarea"};
        for (int i2 = 0; i2 < 64; i2++) {
            g gVar = new g(strArr[i2]);
            f90319j.put(gVar.f90323a, gVar);
        }
        for (String str : f90320k) {
            g gVar2 = new g(str);
            gVar2.f90324c = false;
            gVar2.f90325d = false;
            f90319j.put(gVar2.f90323a, gVar2);
        }
        for (String str2 : f90321l) {
            g gVar3 = (g) f90319j.get(str2);
            coil3.network.g.M(gVar3);
            gVar3.f90326e = true;
        }
        for (String str3 : f90322m) {
            g gVar4 = (g) f90319j.get(str3);
            coil3.network.g.M(gVar4);
            gVar4.f90325d = false;
        }
        for (String str4 : n) {
            g gVar5 = (g) f90319j.get(str4);
            coil3.network.g.M(gVar5);
            gVar5.f90328g = true;
        }
        for (String str5 : o) {
            g gVar6 = (g) f90319j.get(str5);
            coil3.network.g.M(gVar6);
            gVar6.f90329h = true;
        }
        for (String str6 : p) {
            g gVar7 = (g) f90319j.get(str6);
            coil3.network.g.M(gVar7);
            gVar7.f90330i = true;
        }
    }

    public g(String str) {
        this.f90323a = str;
        this.b = org.jsoup.internal.a.a(str);
    }

    public static g valueOf(String str, e eVar) {
        coil3.network.g.M(str);
        HashMap map = f90319j;
        g gVar = (g) map.get(str);
        if (gVar != null) {
            return gVar;
        }
        String strTrim = str.trim();
        if (!eVar.f90317a) {
            strTrim = org.jsoup.internal.a.a(strTrim);
        }
        coil3.network.g.K(strTrim);
        String strA = org.jsoup.internal.a.a(strTrim);
        g gVar2 = (g) map.get(strA);
        if (gVar2 == null) {
            g gVar3 = new g(strTrim);
            gVar3.f90324c = false;
            return gVar3;
        }
        if (!eVar.f90317a || strTrim.equals(strA)) {
            return gVar2;
        }
        try {
            g gVar4 = (g) super.clone();
            gVar4.f90323a = strTrim;
            return gVar4;
        } catch (CloneNotSupportedException e2) {
            kotlinx.io.a.n(e2);
            return null;
        }
    }

    public final Object clone() {
        try {
            return (g) super.clone();
        } catch (CloneNotSupportedException e2) {
            kotlinx.io.a.n(e2);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.f90323a.equals(gVar.f90323a) && this.f90326e == gVar.f90326e && this.f90325d == gVar.f90325d && this.f90324c == gVar.f90324c && this.f90328g == gVar.f90328g && this.f90327f == gVar.f90327f && this.f90329h == gVar.f90329h && this.f90330i == gVar.f90330i;
    }

    public final int hashCode() {
        return (((((((((((((this.f90323a.hashCode() * 31) + (this.f90324c ? 1 : 0)) * 31) + (this.f90325d ? 1 : 0)) * 31) + (this.f90326e ? 1 : 0)) * 31) + (this.f90327f ? 1 : 0)) * 31) + (this.f90328g ? 1 : 0)) * 31) + (this.f90329h ? 1 : 0)) * 31) + (this.f90330i ? 1 : 0);
    }

    public final String toString() {
        return this.f90323a;
    }

    public static g valueOf(String str) {
        return valueOf(str, e.f90316d);
    }
}
