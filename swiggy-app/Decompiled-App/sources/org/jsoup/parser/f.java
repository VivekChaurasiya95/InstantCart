package org.jsoup.parser;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import java.io.StringReader;
import java.util.Collections;
import java.util.List;
import org.jsoup.select.Elements;

/* JADX INFO: loaded from: classes8.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f90318a;
    public final ParseErrorList b = new ParseErrorList(0);

    public f(b bVar) {
        this.f90318a = bVar;
    }

    public final List a(String str, org.jsoup.nodes.i iVar, String str2) {
        HtmlTreeBuilderState htmlTreeBuilderState = HtmlTreeBuilderState.Initial;
        b bVar = this.f90318a;
        bVar.f90299k = htmlTreeBuilderState;
        bVar.r(new StringReader(str), str2, this);
        bVar.p = iVar;
        bVar.v = true;
        org.jsoup.nodes.n nVarX = iVar.x();
        if ((nVarX instanceof org.jsoup.nodes.g ? (org.jsoup.nodes.g) nVarX : null) != null) {
            org.jsoup.nodes.g gVar = bVar.f90359d;
            org.jsoup.nodes.n nVarX2 = iVar.x();
            gVar.f90278k = (nVarX2 instanceof org.jsoup.nodes.g ? (org.jsoup.nodes.g) nVarX2 : null).f90278k;
        }
        String str3 = iVar.f90281c.b;
        if (org.jsoup.internal.b.b(str3, EntityTileTextContainer.TITLE, "textarea")) {
            bVar.f90358c.f90346c = TokeniserState.Rcdata;
        } else if (org.jsoup.internal.b.b(str3, "iframe", "noembed", "noframes", ComposeSessionReplayConstants.CSS.STYLE, "xmp")) {
            bVar.f90358c.f90346c = TokeniserState.Rawtext;
        } else if (str3.equals("script")) {
            bVar.f90358c.f90346c = TokeniserState.ScriptData;
        } else if (str3.equals("noscript")) {
            bVar.f90358c.f90346c = TokeniserState.Data;
        } else {
            boolean zEquals = str3.equals("plaintext");
            q qVar = bVar.f90358c;
            if (zEquals) {
                qVar.f90346c = TokeniserState.Data;
            } else {
                qVar.f90346c = TokeniserState.Data;
            }
        }
        org.jsoup.nodes.i iVar2 = new org.jsoup.nodes.i(g.valueOf("html", bVar.f90363h), str2, null);
        bVar.f90359d.z(iVar2);
        bVar.f90360e.add(iVar2);
        bVar.G();
        Elements elements = new Elements();
        org.jsoup.nodes.i.y(iVar, elements);
        elements.add(0, iVar);
        for (org.jsoup.nodes.i iVar3 : elements) {
            if (iVar3 instanceof org.jsoup.nodes.l) {
                bVar.o = (org.jsoup.nodes.l) iVar3;
                break;
            }
        }
        bVar.e();
        return Collections.unmodifiableList(iVar2.k());
    }
}
