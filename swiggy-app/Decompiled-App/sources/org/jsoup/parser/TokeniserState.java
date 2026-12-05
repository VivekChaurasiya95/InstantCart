package org.jsoup.parser;

import com.newrelic.agent.android.util.SafeJsonPrimitive;
import java.util.Locale;
import org.apache.commons.io.IOUtils;
import org.bouncycastle.crypto.agreement.jpake.JPAKEParticipant;

/* JADX INFO: loaded from: classes8.dex */
enum TokeniserState {
    Data { // from class: org.jsoup.parser.TokeniserState.1
        @Override // org.jsoup.parser.TokeniserState
        public void read(q qVar, a aVar) {
            char cJ = aVar.j();
            if (cJ == 0) {
                qVar.m(this);
                qVar.f(aVar.d());
            } else {
                if (cJ == '&') {
                    qVar.a(TokeniserState.CharacterReferenceInData);
                    return;
                }
                if (cJ == '<') {
                    qVar.a(TokeniserState.TagOpen);
                } else if (cJ != 65535) {
                    qVar.g(aVar.e());
                } else {
                    qVar.h(new l());
                }
            }
        }
    },
    CharacterReferenceInData { // from class: org.jsoup.parser.TokeniserState.2
        @Override // org.jsoup.parser.TokeniserState
        public void read(q qVar, a aVar) {
            TokeniserState.readCharRef(qVar, TokeniserState.Data);
        }
    },
    Rcdata { // from class: org.jsoup.parser.TokeniserState.3
        @Override // org.jsoup.parser.TokeniserState
        public void read(q qVar, a aVar) {
            char cJ = aVar.j();
            if (cJ == 0) {
                qVar.m(this);
                aVar.a();
                qVar.f(TokeniserState.replacementChar);
            } else {
                if (cJ == '&') {
                    qVar.a(TokeniserState.CharacterReferenceInRcdata);
                    return;
                }
                if (cJ == '<') {
                    qVar.a(TokeniserState.RcdataLessthanSign);
                } else if (cJ != 65535) {
                    qVar.g(aVar.e());
                } else {
                    qVar.h(new l());
                }
            }
        }
    },
    CharacterReferenceInRcdata { // from class: org.jsoup.parser.TokeniserState.4
        @Override // org.jsoup.parser.TokeniserState
        public void read(q qVar, a aVar) {
            TokeniserState.readCharRef(qVar, TokeniserState.Rcdata);
        }
    },
    Rawtext { // from class: org.jsoup.parser.TokeniserState.5
        @Override // org.jsoup.parser.TokeniserState
        public void read(q qVar, a aVar) {
            TokeniserState.readRawData(qVar, aVar, this, TokeniserState.RawtextLessthanSign);
        }
    },
    ScriptData { // from class: org.jsoup.parser.TokeniserState.6
        @Override // org.jsoup.parser.TokeniserState
        public void read(q qVar, a aVar) {
            TokeniserState.readRawData(qVar, aVar, this, TokeniserState.ScriptDataLessthanSign);
        }
    },
    PLAINTEXT { // from class: org.jsoup.parser.TokeniserState.7
        @Override // org.jsoup.parser.TokeniserState
        public void read(q qVar, a aVar) {
            char cJ = aVar.j();
            if (cJ == 0) {
                qVar.m(this);
                aVar.a();
                qVar.f(TokeniserState.replacementChar);
            } else if (cJ != 65535) {
                qVar.g(aVar.g(TokeniserState.nullChar));
            } else {
                qVar.h(new l());
            }
        }
    },
    TagOpen { // from class: org.jsoup.parser.TokeniserState.8
        @Override // org.jsoup.parser.TokeniserState
        public void read(q qVar, a aVar) {
            char cJ = aVar.j();
            if (cJ == '!') {
                qVar.a(TokeniserState.MarkupDeclarationOpen);
                return;
            }
            if (cJ == '/') {
                qVar.a(TokeniserState.EndTagOpen);
                return;
            }
            if (cJ == '?') {
                qVar.n.f();
                qVar.a(TokeniserState.BogusComment);
            } else if (aVar.p()) {
                qVar.d(true);
                qVar.f90346c = TokeniserState.TagName;
            } else {
                qVar.m(this);
                qVar.f('<');
                qVar.f90346c = TokeniserState.Data;
            }
        }
    },
    EndTagOpen { // from class: org.jsoup.parser.TokeniserState.9
        @Override // org.jsoup.parser.TokeniserState
        public void read(q qVar, a aVar) {
            if (aVar.k()) {
                qVar.l(this);
                qVar.g("</");
                qVar.f90346c = TokeniserState.Data;
            } else if (aVar.p()) {
                qVar.d(false);
                qVar.f90346c = TokeniserState.TagName;
            } else if (aVar.n('>')) {
                qVar.m(this);
                qVar.a(TokeniserState.Data);
            } else {
                qVar.m(this);
                qVar.n.f();
                qVar.a(TokeniserState.BogusComment);
            }
        }
    },
    TagName { // from class: org.jsoup.parser.TokeniserState.10
        @Override // org.jsoup.parser.TokeniserState
        public void read(q qVar, a aVar) {
            char c2;
            aVar.b();
            int i2 = aVar.f90294e;
            int i3 = aVar.f90292c;
            char[] cArr = aVar.f90291a;
            int i4 = i2;
            while (i4 < i3 && (c2 = cArr[i4]) != 0 && c2 != ' ' && c2 != '/' && c2 != '<' && c2 != '>' && c2 != '\t' && c2 != '\n' && c2 != '\f' && c2 != '\r') {
                i4++;
            }
            aVar.f90294e = i4;
            qVar.f90352i.l(i4 > i2 ? a.c(aVar.f90291a, aVar.f90297h, i2, i4 - i2) : "");
            char cD = aVar.d();
            if (cD == 0) {
                qVar.f90352i.l(TokeniserState.replacementStr);
                return;
            }
            if (cD != ' ') {
                if (cD == '/') {
                    qVar.f90346c = TokeniserState.SelfClosingStartTag;
                    return;
                }
                if (cD == '<') {
                    aVar.t();
                    qVar.m(this);
                } else if (cD != '>') {
                    if (cD == 65535) {
                        qVar.l(this);
                        qVar.f90346c = TokeniserState.Data;
                        return;
                    } else if (cD != '\t' && cD != '\n' && cD != '\f' && cD != '\r') {
                        o oVar = qVar.f90352i;
                        oVar.getClass();
                        oVar.l(String.valueOf(cD));
                        return;
                    }
                }
                qVar.k();
                qVar.f90346c = TokeniserState.Data;
                return;
            }
            qVar.f90346c = TokeniserState.BeforeAttributeName;
        }
    },
    RcdataLessthanSign { // from class: org.jsoup.parser.TokeniserState.11
        @Override // org.jsoup.parser.TokeniserState
        public void read(q qVar, a aVar) {
            if (aVar.n(IOUtils.DIR_SEPARATOR_UNIX)) {
                qVar.e();
                qVar.a(TokeniserState.RCDATAEndTagOpen);
                return;
            }
            if (aVar.p() && qVar.o != null) {
                String str = "</" + qVar.o;
                Locale locale = Locale.ENGLISH;
                String lowerCase = str.toLowerCase(locale);
                String upperCase = str.toUpperCase(locale);
                if (aVar.q(lowerCase) <= -1 && aVar.q(upperCase) <= -1) {
                    o oVarD = qVar.d(false);
                    oVarD.n(qVar.o);
                    qVar.f90352i = oVarD;
                    qVar.k();
                    aVar.t();
                    qVar.f90346c = TokeniserState.Data;
                    return;
                }
            }
            qVar.g("<");
            qVar.f90346c = TokeniserState.Rcdata;
        }
    },
    RCDATAEndTagOpen { // from class: org.jsoup.parser.TokeniserState.12
        @Override // org.jsoup.parser.TokeniserState
        public void read(q qVar, a aVar) {
            if (!aVar.p()) {
                qVar.g("</");
                qVar.f90346c = TokeniserState.Rcdata;
                return;
            }
            qVar.d(false);
            o oVar = qVar.f90352i;
            char cJ = aVar.j();
            oVar.getClass();
            oVar.l(String.valueOf(cJ));
            qVar.f90351h.append(aVar.j());
            qVar.a(TokeniserState.RCDATAEndTagName);
        }
    },
    RCDATAEndTagName { // from class: org.jsoup.parser.TokeniserState.13
        private void anythingElse(q qVar, a aVar) {
            qVar.g("</".concat(qVar.f90351h.toString()));
            aVar.t();
            qVar.f90346c = TokeniserState.Rcdata;
        }

        @Override // org.jsoup.parser.TokeniserState
        public void read(q qVar, a aVar) {
            if (aVar.p()) {
                String strF = aVar.f();
                qVar.f90352i.l(strF);
                qVar.f90351h.append(strF);
                return;
            }
            char cD = aVar.d();
            if (cD == '\t' || cD == '\n' || cD == '\f' || cD == '\r' || cD == ' ') {
                if (qVar.n()) {
                    qVar.f90346c = TokeniserState.BeforeAttributeName;
                    return;
                } else {
                    anythingElse(qVar, aVar);
                    return;
                }
            }
            if (cD == '/') {
                if (qVar.n()) {
                    qVar.f90346c = TokeniserState.SelfClosingStartTag;
                    return;
                } else {
                    anythingElse(qVar, aVar);
                    return;
                }
            }
            if (cD != '>') {
                anythingElse(qVar, aVar);
            } else if (!qVar.n()) {
                anythingElse(qVar, aVar);
            } else {
                qVar.k();
                qVar.f90346c = TokeniserState.Data;
            }
        }
    },
    RawtextLessthanSign { // from class: org.jsoup.parser.TokeniserState.14
        @Override // org.jsoup.parser.TokeniserState
        public void read(q qVar, a aVar) {
            if (aVar.n(IOUtils.DIR_SEPARATOR_UNIX)) {
                qVar.e();
                qVar.a(TokeniserState.RawtextEndTagOpen);
            } else {
                qVar.f('<');
                qVar.f90346c = TokeniserState.Rawtext;
            }
        }
    },
    RawtextEndTagOpen { // from class: org.jsoup.parser.TokeniserState.15
        @Override // org.jsoup.parser.TokeniserState
        public void read(q qVar, a aVar) {
            TokeniserState.readEndTag(qVar, aVar, TokeniserState.RawtextEndTagName, TokeniserState.Rawtext);
        }
    },
    RawtextEndTagName { // from class: org.jsoup.parser.TokeniserState.16
        @Override // org.jsoup.parser.TokeniserState
        public void read(q qVar, a aVar) {
            TokeniserState.handleDataEndTag(qVar, aVar, TokeniserState.Rawtext);
        }
    },
    ScriptDataLessthanSign { // from class: org.jsoup.parser.TokeniserState.17
        @Override // org.jsoup.parser.TokeniserState
        public void read(q qVar, a aVar) {
            char cD = aVar.d();
            if (cD == '!') {
                qVar.g("<!");
                qVar.f90346c = TokeniserState.ScriptDataEscapeStart;
                return;
            }
            if (cD == '/') {
                qVar.e();
                qVar.f90346c = TokeniserState.ScriptDataEndTagOpen;
            } else if (cD != 65535) {
                qVar.g("<");
                aVar.t();
                qVar.f90346c = TokeniserState.ScriptData;
            } else {
                qVar.g("<");
                qVar.l(this);
                qVar.f90346c = TokeniserState.Data;
            }
        }
    },
    ScriptDataEndTagOpen { // from class: org.jsoup.parser.TokeniserState.18
        @Override // org.jsoup.parser.TokeniserState
        public void read(q qVar, a aVar) {
            TokeniserState.readEndTag(qVar, aVar, TokeniserState.ScriptDataEndTagName, TokeniserState.ScriptData);
        }
    },
    ScriptDataEndTagName { // from class: org.jsoup.parser.TokeniserState.19
        @Override // org.jsoup.parser.TokeniserState
        public void read(q qVar, a aVar) {
            TokeniserState.handleDataEndTag(qVar, aVar, TokeniserState.ScriptData);
        }
    },
    ScriptDataEscapeStart { // from class: org.jsoup.parser.TokeniserState.20
        @Override // org.jsoup.parser.TokeniserState
        public void read(q qVar, a aVar) {
            if (!aVar.n('-')) {
                qVar.f90346c = TokeniserState.ScriptData;
            } else {
                qVar.f('-');
                qVar.a(TokeniserState.ScriptDataEscapeStartDash);
            }
        }
    },
    ScriptDataEscapeStartDash { // from class: org.jsoup.parser.TokeniserState.21
        @Override // org.jsoup.parser.TokeniserState
        public void read(q qVar, a aVar) {
            if (!aVar.n('-')) {
                qVar.f90346c = TokeniserState.ScriptData;
            } else {
                qVar.f('-');
                qVar.a(TokeniserState.ScriptDataEscapedDashDash);
            }
        }
    },
    ScriptDataEscaped { // from class: org.jsoup.parser.TokeniserState.22
        @Override // org.jsoup.parser.TokeniserState
        public void read(q qVar, a aVar) {
            if (aVar.k()) {
                qVar.l(this);
                qVar.f90346c = TokeniserState.Data;
                return;
            }
            char cJ = aVar.j();
            if (cJ == 0) {
                qVar.m(this);
                aVar.a();
                qVar.f(TokeniserState.replacementChar);
            } else if (cJ == '-') {
                qVar.f('-');
                qVar.a(TokeniserState.ScriptDataEscapedDash);
            } else if (cJ != '<') {
                qVar.g(aVar.h('-', '<', TokeniserState.nullChar));
            } else {
                qVar.a(TokeniserState.ScriptDataEscapedLessthanSign);
            }
        }
    },
    ScriptDataEscapedDash { // from class: org.jsoup.parser.TokeniserState.23
        @Override // org.jsoup.parser.TokeniserState
        public void read(q qVar, a aVar) {
            if (aVar.k()) {
                qVar.l(this);
                qVar.f90346c = TokeniserState.Data;
                return;
            }
            char cD = aVar.d();
            if (cD == 0) {
                qVar.m(this);
                qVar.f(TokeniserState.replacementChar);
                qVar.f90346c = TokeniserState.ScriptDataEscaped;
            } else if (cD == '-') {
                qVar.f(cD);
                qVar.f90346c = TokeniserState.ScriptDataEscapedDashDash;
            } else if (cD == '<') {
                qVar.f90346c = TokeniserState.ScriptDataEscapedLessthanSign;
            } else {
                qVar.f(cD);
                qVar.f90346c = TokeniserState.ScriptDataEscaped;
            }
        }
    },
    ScriptDataEscapedDashDash { // from class: org.jsoup.parser.TokeniserState.24
        @Override // org.jsoup.parser.TokeniserState
        public void read(q qVar, a aVar) {
            if (aVar.k()) {
                qVar.l(this);
                qVar.f90346c = TokeniserState.Data;
                return;
            }
            char cD = aVar.d();
            if (cD == 0) {
                qVar.m(this);
                qVar.f(TokeniserState.replacementChar);
                qVar.f90346c = TokeniserState.ScriptDataEscaped;
            } else {
                if (cD == '-') {
                    qVar.f(cD);
                    return;
                }
                if (cD == '<') {
                    qVar.f90346c = TokeniserState.ScriptDataEscapedLessthanSign;
                } else if (cD != '>') {
                    qVar.f(cD);
                    qVar.f90346c = TokeniserState.ScriptDataEscaped;
                } else {
                    qVar.f(cD);
                    qVar.f90346c = TokeniserState.ScriptData;
                }
            }
        }
    },
    ScriptDataEscapedLessthanSign { // from class: org.jsoup.parser.TokeniserState.25
        @Override // org.jsoup.parser.TokeniserState
        public void read(q qVar, a aVar) {
            if (aVar.p()) {
                qVar.e();
                qVar.f90351h.append(aVar.j());
                qVar.g("<" + aVar.j());
                qVar.a(TokeniserState.ScriptDataDoubleEscapeStart);
                return;
            }
            if (aVar.n(IOUtils.DIR_SEPARATOR_UNIX)) {
                qVar.e();
                qVar.a(TokeniserState.ScriptDataEscapedEndTagOpen);
            } else {
                qVar.f('<');
                qVar.f90346c = TokeniserState.ScriptDataEscaped;
            }
        }
    },
    ScriptDataEscapedEndTagOpen { // from class: org.jsoup.parser.TokeniserState.26
        @Override // org.jsoup.parser.TokeniserState
        public void read(q qVar, a aVar) {
            if (!aVar.p()) {
                qVar.g("</");
                qVar.f90346c = TokeniserState.ScriptDataEscaped;
                return;
            }
            qVar.d(false);
            o oVar = qVar.f90352i;
            char cJ = aVar.j();
            oVar.getClass();
            oVar.l(String.valueOf(cJ));
            qVar.f90351h.append(aVar.j());
            qVar.a(TokeniserState.ScriptDataEscapedEndTagName);
        }
    },
    ScriptDataEscapedEndTagName { // from class: org.jsoup.parser.TokeniserState.27
        @Override // org.jsoup.parser.TokeniserState
        public void read(q qVar, a aVar) {
            TokeniserState.handleDataEndTag(qVar, aVar, TokeniserState.ScriptDataEscaped);
        }
    },
    ScriptDataDoubleEscapeStart { // from class: org.jsoup.parser.TokeniserState.28
        @Override // org.jsoup.parser.TokeniserState
        public void read(q qVar, a aVar) {
            TokeniserState.handleDataDoubleEscapeTag(qVar, aVar, TokeniserState.ScriptDataDoubleEscaped, TokeniserState.ScriptDataEscaped);
        }
    },
    ScriptDataDoubleEscaped { // from class: org.jsoup.parser.TokeniserState.29
        @Override // org.jsoup.parser.TokeniserState
        public void read(q qVar, a aVar) {
            char cJ = aVar.j();
            if (cJ == 0) {
                qVar.m(this);
                aVar.a();
                qVar.f(TokeniserState.replacementChar);
            } else if (cJ == '-') {
                qVar.f(cJ);
                qVar.a(TokeniserState.ScriptDataDoubleEscapedDash);
            } else if (cJ == '<') {
                qVar.f(cJ);
                qVar.a(TokeniserState.ScriptDataDoubleEscapedLessthanSign);
            } else if (cJ != 65535) {
                qVar.g(aVar.h('-', '<', TokeniserState.nullChar));
            } else {
                qVar.l(this);
                qVar.f90346c = TokeniserState.Data;
            }
        }
    },
    ScriptDataDoubleEscapedDash { // from class: org.jsoup.parser.TokeniserState.30
        @Override // org.jsoup.parser.TokeniserState
        public void read(q qVar, a aVar) {
            char cD = aVar.d();
            if (cD == 0) {
                qVar.m(this);
                qVar.f(TokeniserState.replacementChar);
                qVar.f90346c = TokeniserState.ScriptDataDoubleEscaped;
            } else if (cD == '-') {
                qVar.f(cD);
                qVar.f90346c = TokeniserState.ScriptDataDoubleEscapedDashDash;
            } else if (cD == '<') {
                qVar.f(cD);
                qVar.f90346c = TokeniserState.ScriptDataDoubleEscapedLessthanSign;
            } else if (cD != 65535) {
                qVar.f(cD);
                qVar.f90346c = TokeniserState.ScriptDataDoubleEscaped;
            } else {
                qVar.l(this);
                qVar.f90346c = TokeniserState.Data;
            }
        }
    },
    ScriptDataDoubleEscapedDashDash { // from class: org.jsoup.parser.TokeniserState.31
        @Override // org.jsoup.parser.TokeniserState
        public void read(q qVar, a aVar) {
            char cD = aVar.d();
            if (cD == 0) {
                qVar.m(this);
                qVar.f(TokeniserState.replacementChar);
                qVar.f90346c = TokeniserState.ScriptDataDoubleEscaped;
                return;
            }
            if (cD == '-') {
                qVar.f(cD);
                return;
            }
            if (cD == '<') {
                qVar.f(cD);
                qVar.f90346c = TokeniserState.ScriptDataDoubleEscapedLessthanSign;
            } else if (cD == '>') {
                qVar.f(cD);
                qVar.f90346c = TokeniserState.ScriptData;
            } else if (cD != 65535) {
                qVar.f(cD);
                qVar.f90346c = TokeniserState.ScriptDataDoubleEscaped;
            } else {
                qVar.l(this);
                qVar.f90346c = TokeniserState.Data;
            }
        }
    },
    ScriptDataDoubleEscapedLessthanSign { // from class: org.jsoup.parser.TokeniserState.32
        @Override // org.jsoup.parser.TokeniserState
        public void read(q qVar, a aVar) {
            if (!aVar.n(IOUtils.DIR_SEPARATOR_UNIX)) {
                qVar.f90346c = TokeniserState.ScriptDataDoubleEscaped;
                return;
            }
            qVar.f(IOUtils.DIR_SEPARATOR_UNIX);
            qVar.e();
            qVar.a(TokeniserState.ScriptDataDoubleEscapeEnd);
        }
    },
    ScriptDataDoubleEscapeEnd { // from class: org.jsoup.parser.TokeniserState.33
        @Override // org.jsoup.parser.TokeniserState
        public void read(q qVar, a aVar) {
            TokeniserState.handleDataDoubleEscapeTag(qVar, aVar, TokeniserState.ScriptDataEscaped, TokeniserState.ScriptDataDoubleEscaped);
        }
    },
    BeforeAttributeName { // from class: org.jsoup.parser.TokeniserState.34
        @Override // org.jsoup.parser.TokeniserState
        public void read(q qVar, a aVar) {
            char cD = aVar.d();
            if (cD == 0) {
                aVar.t();
                qVar.m(this);
                qVar.f90352i.o();
                qVar.f90346c = TokeniserState.AttributeName;
                return;
            }
            if (cD != ' ') {
                if (cD != '\"' && cD != '\'') {
                    if (cD == '/') {
                        qVar.f90346c = TokeniserState.SelfClosingStartTag;
                        return;
                    }
                    if (cD == 65535) {
                        qVar.l(this);
                        qVar.f90346c = TokeniserState.Data;
                        return;
                    }
                    if (cD == '\t' || cD == '\n' || cD == '\f' || cD == '\r') {
                        return;
                    }
                    switch (cD) {
                        case JPAKEParticipant.STATE_ROUND_3_CREATED /* 60 */:
                            aVar.t();
                            qVar.m(this);
                            break;
                        case '=':
                            break;
                        case '>':
                            break;
                        default:
                            qVar.f90352i.o();
                            aVar.t();
                            qVar.f90346c = TokeniserState.AttributeName;
                            return;
                    }
                    qVar.k();
                    qVar.f90346c = TokeniserState.Data;
                    return;
                }
                qVar.m(this);
                qVar.f90352i.o();
                qVar.f90352i.h(cD);
                qVar.f90346c = TokeniserState.AttributeName;
            }
        }
    },
    AttributeName { // from class: org.jsoup.parser.TokeniserState.35
        @Override // org.jsoup.parser.TokeniserState
        public void read(q qVar, a aVar) {
            String strI = aVar.i(TokeniserState.attributeNameCharsSorted);
            o oVar = qVar.f90352i;
            String str = oVar.f90337d;
            if (str != null) {
                strI = str.concat(strI);
            }
            oVar.f90337d = strI;
            char cD = aVar.d();
            if (cD == 0) {
                qVar.m(this);
                qVar.f90352i.h(TokeniserState.replacementChar);
                return;
            }
            if (cD != ' ') {
                if (cD != '\"' && cD != '\'') {
                    if (cD == '/') {
                        qVar.f90346c = TokeniserState.SelfClosingStartTag;
                        return;
                    }
                    if (cD == 65535) {
                        qVar.l(this);
                        qVar.f90346c = TokeniserState.Data;
                        return;
                    }
                    if (cD != '\t' && cD != '\n' && cD != '\f' && cD != '\r') {
                        switch (cD) {
                            case JPAKEParticipant.STATE_ROUND_3_CREATED /* 60 */:
                                break;
                            case '=':
                                qVar.f90346c = TokeniserState.BeforeAttributeValue;
                                break;
                            case '>':
                                qVar.k();
                                qVar.f90346c = TokeniserState.Data;
                                break;
                            default:
                                qVar.f90352i.h(cD);
                                break;
                        }
                        return;
                    }
                }
                qVar.m(this);
                qVar.f90352i.h(cD);
                return;
            }
            qVar.f90346c = TokeniserState.AfterAttributeName;
        }
    },
    AfterAttributeName { // from class: org.jsoup.parser.TokeniserState.36
        @Override // org.jsoup.parser.TokeniserState
        public void read(q qVar, a aVar) {
            char cD = aVar.d();
            if (cD == 0) {
                qVar.m(this);
                qVar.f90352i.h(TokeniserState.replacementChar);
                qVar.f90346c = TokeniserState.AttributeName;
                return;
            }
            if (cD != ' ') {
                if (cD != '\"' && cD != '\'') {
                    if (cD == '/') {
                        qVar.f90346c = TokeniserState.SelfClosingStartTag;
                        return;
                    }
                    if (cD == 65535) {
                        qVar.l(this);
                        qVar.f90346c = TokeniserState.Data;
                        return;
                    }
                    if (cD == '\t' || cD == '\n' || cD == '\f' || cD == '\r') {
                        return;
                    }
                    switch (cD) {
                        case JPAKEParticipant.STATE_ROUND_3_CREATED /* 60 */:
                            break;
                        case '=':
                            qVar.f90346c = TokeniserState.BeforeAttributeValue;
                            break;
                        case '>':
                            qVar.k();
                            qVar.f90346c = TokeniserState.Data;
                            break;
                        default:
                            qVar.f90352i.o();
                            aVar.t();
                            qVar.f90346c = TokeniserState.AttributeName;
                            break;
                    }
                    return;
                }
                qVar.m(this);
                qVar.f90352i.o();
                qVar.f90352i.h(cD);
                qVar.f90346c = TokeniserState.AttributeName;
            }
        }
    },
    BeforeAttributeValue { // from class: org.jsoup.parser.TokeniserState.37
        @Override // org.jsoup.parser.TokeniserState
        public void read(q qVar, a aVar) {
            char cD = aVar.d();
            if (cD == 0) {
                qVar.m(this);
                qVar.f90352i.i(TokeniserState.replacementChar);
                qVar.f90346c = TokeniserState.AttributeValue_unquoted;
                return;
            }
            if (cD != ' ') {
                if (cD == '\"') {
                    qVar.f90346c = TokeniserState.AttributeValue_doubleQuoted;
                    return;
                }
                if (cD != '`') {
                    if (cD == 65535) {
                        qVar.l(this);
                        qVar.k();
                        qVar.f90346c = TokeniserState.Data;
                        return;
                    }
                    if (cD == '\t' || cD == '\n' || cD == '\f' || cD == '\r') {
                        return;
                    }
                    if (cD == '&') {
                        aVar.t();
                        qVar.f90346c = TokeniserState.AttributeValue_unquoted;
                        return;
                    }
                    if (cD == '\'') {
                        qVar.f90346c = TokeniserState.AttributeValue_singleQuoted;
                        return;
                    }
                    switch (cD) {
                        case JPAKEParticipant.STATE_ROUND_3_CREATED /* 60 */:
                        case '=':
                            break;
                        case '>':
                            qVar.m(this);
                            qVar.k();
                            qVar.f90346c = TokeniserState.Data;
                            break;
                        default:
                            aVar.t();
                            qVar.f90346c = TokeniserState.AttributeValue_unquoted;
                            break;
                    }
                    return;
                }
                qVar.m(this);
                qVar.f90352i.i(cD);
                qVar.f90346c = TokeniserState.AttributeValue_unquoted;
            }
        }
    },
    AttributeValue_doubleQuoted { // from class: org.jsoup.parser.TokeniserState.38
        @Override // org.jsoup.parser.TokeniserState
        public void read(q qVar, a aVar) {
            String strI = aVar.i(TokeniserState.attributeDoubleValueCharsSorted);
            if (strI.length() > 0) {
                qVar.f90352i.j(strI);
            } else {
                qVar.f90352i.f90340g = true;
            }
            char cD = aVar.d();
            if (cD == 0) {
                qVar.m(this);
                qVar.f90352i.i(TokeniserState.replacementChar);
                return;
            }
            if (cD == '\"') {
                qVar.f90346c = TokeniserState.AfterAttributeValue_quoted;
                return;
            }
            if (cD != '&') {
                if (cD != 65535) {
                    qVar.f90352i.i(cD);
                    return;
                } else {
                    qVar.l(this);
                    qVar.f90346c = TokeniserState.Data;
                    return;
                }
            }
            int[] iArrC = qVar.c('\"', true);
            o oVar = qVar.f90352i;
            if (iArrC != null) {
                oVar.k(iArrC);
            } else {
                oVar.i('&');
            }
        }
    },
    AttributeValue_singleQuoted { // from class: org.jsoup.parser.TokeniserState.39
        @Override // org.jsoup.parser.TokeniserState
        public void read(q qVar, a aVar) {
            String strI = aVar.i(TokeniserState.attributeSingleValueCharsSorted);
            if (strI.length() > 0) {
                qVar.f90352i.j(strI);
            } else {
                qVar.f90352i.f90340g = true;
            }
            char cD = aVar.d();
            if (cD == 0) {
                qVar.m(this);
                qVar.f90352i.i(TokeniserState.replacementChar);
                return;
            }
            if (cD == 65535) {
                qVar.l(this);
                qVar.f90346c = TokeniserState.Data;
                return;
            }
            if (cD != '&') {
                if (cD != '\'') {
                    qVar.f90352i.i(cD);
                    return;
                } else {
                    qVar.f90346c = TokeniserState.AfterAttributeValue_quoted;
                    return;
                }
            }
            int[] iArrC = qVar.c('\'', true);
            o oVar = qVar.f90352i;
            if (iArrC != null) {
                oVar.k(iArrC);
            } else {
                oVar.i('&');
            }
        }
    },
    AttributeValue_unquoted { // from class: org.jsoup.parser.TokeniserState.40
        @Override // org.jsoup.parser.TokeniserState
        public void read(q qVar, a aVar) {
            String strI = aVar.i(TokeniserState.attributeValueUnquoted);
            if (strI.length() > 0) {
                qVar.f90352i.j(strI);
            }
            char cD = aVar.d();
            if (cD == 0) {
                qVar.m(this);
                qVar.f90352i.i(TokeniserState.replacementChar);
                return;
            }
            if (cD != ' ') {
                if (cD != '\"' && cD != '`') {
                    if (cD == 65535) {
                        qVar.l(this);
                        qVar.f90346c = TokeniserState.Data;
                        return;
                    }
                    if (cD != '\t' && cD != '\n' && cD != '\f' && cD != '\r') {
                        if (cD == '&') {
                            int[] iArrC = qVar.c('>', true);
                            o oVar = qVar.f90352i;
                            if (iArrC != null) {
                                oVar.k(iArrC);
                                return;
                            } else {
                                oVar.i('&');
                                return;
                            }
                        }
                        if (cD != '\'') {
                            switch (cD) {
                                case JPAKEParticipant.STATE_ROUND_3_CREATED /* 60 */:
                                case '=':
                                    break;
                                case '>':
                                    qVar.k();
                                    qVar.f90346c = TokeniserState.Data;
                                    break;
                                default:
                                    qVar.f90352i.i(cD);
                                    break;
                            }
                            return;
                        }
                    }
                }
                qVar.m(this);
                qVar.f90352i.i(cD);
                return;
            }
            qVar.f90346c = TokeniserState.BeforeAttributeName;
        }
    },
    AfterAttributeValue_quoted { // from class: org.jsoup.parser.TokeniserState.41
        @Override // org.jsoup.parser.TokeniserState
        public void read(q qVar, a aVar) {
            char cD = aVar.d();
            if (cD == '\t' || cD == '\n' || cD == '\f' || cD == '\r' || cD == ' ') {
                qVar.f90346c = TokeniserState.BeforeAttributeName;
                return;
            }
            if (cD == '/') {
                qVar.f90346c = TokeniserState.SelfClosingStartTag;
                return;
            }
            if (cD == '>') {
                qVar.k();
                qVar.f90346c = TokeniserState.Data;
            } else if (cD == 65535) {
                qVar.l(this);
                qVar.f90346c = TokeniserState.Data;
            } else {
                aVar.t();
                qVar.m(this);
                qVar.f90346c = TokeniserState.BeforeAttributeName;
            }
        }
    },
    SelfClosingStartTag { // from class: org.jsoup.parser.TokeniserState.42
        @Override // org.jsoup.parser.TokeniserState
        public void read(q qVar, a aVar) {
            char cD = aVar.d();
            if (cD == '>') {
                qVar.f90352i.f90342i = true;
                qVar.k();
                qVar.f90346c = TokeniserState.Data;
            } else if (cD == 65535) {
                qVar.l(this);
                qVar.f90346c = TokeniserState.Data;
            } else {
                aVar.t();
                qVar.m(this);
                qVar.f90346c = TokeniserState.BeforeAttributeName;
            }
        }
    },
    BogusComment { // from class: org.jsoup.parser.TokeniserState.43
        @Override // org.jsoup.parser.TokeniserState
        public void read(q qVar, a aVar) {
            aVar.t();
            qVar.n.i(aVar.g('>'));
            char cD = aVar.d();
            if (cD == '>' || cD == 65535) {
                qVar.i();
                qVar.f90346c = TokeniserState.Data;
            }
        }
    },
    MarkupDeclarationOpen { // from class: org.jsoup.parser.TokeniserState.44
        @Override // org.jsoup.parser.TokeniserState
        public void read(q qVar, a aVar) {
            if (aVar.l("--")) {
                qVar.n.f();
                qVar.f90346c = TokeniserState.CommentStart;
            } else {
                if (aVar.m("DOCTYPE")) {
                    qVar.f90346c = TokeniserState.Doctype;
                    return;
                }
                if (aVar.l("[CDATA[")) {
                    qVar.e();
                    qVar.f90346c = TokeniserState.CdataSection;
                } else {
                    qVar.m(this);
                    qVar.n.f();
                    qVar.a(TokeniserState.BogusComment);
                }
            }
        }
    },
    CommentStart { // from class: org.jsoup.parser.TokeniserState.45
        @Override // org.jsoup.parser.TokeniserState
        public void read(q qVar, a aVar) {
            char cD = aVar.d();
            if (cD == 0) {
                qVar.m(this);
                qVar.n.h(TokeniserState.replacementChar);
                qVar.f90346c = TokeniserState.Comment;
                return;
            }
            if (cD == '-') {
                qVar.f90346c = TokeniserState.CommentStartDash;
                return;
            }
            if (cD == '>') {
                qVar.m(this);
                qVar.i();
                qVar.f90346c = TokeniserState.Data;
            } else if (cD != 65535) {
                aVar.t();
                qVar.f90346c = TokeniserState.Comment;
            } else {
                qVar.l(this);
                qVar.i();
                qVar.f90346c = TokeniserState.Data;
            }
        }
    },
    CommentStartDash { // from class: org.jsoup.parser.TokeniserState.46
        @Override // org.jsoup.parser.TokeniserState
        public void read(q qVar, a aVar) {
            char cD = aVar.d();
            if (cD == 0) {
                qVar.m(this);
                qVar.n.h(TokeniserState.replacementChar);
                qVar.f90346c = TokeniserState.Comment;
                return;
            }
            if (cD == '-') {
                qVar.f90346c = TokeniserState.CommentStartDash;
                return;
            }
            if (cD == '>') {
                qVar.m(this);
                qVar.i();
                qVar.f90346c = TokeniserState.Data;
            } else if (cD != 65535) {
                qVar.n.h(cD);
                qVar.f90346c = TokeniserState.Comment;
            } else {
                qVar.l(this);
                qVar.i();
                qVar.f90346c = TokeniserState.Data;
            }
        }
    },
    Comment { // from class: org.jsoup.parser.TokeniserState.47
        @Override // org.jsoup.parser.TokeniserState
        public void read(q qVar, a aVar) {
            char cJ = aVar.j();
            if (cJ == 0) {
                qVar.m(this);
                aVar.a();
                qVar.n.h(TokeniserState.replacementChar);
            } else if (cJ == '-') {
                qVar.a(TokeniserState.CommentEndDash);
            } else {
                if (cJ != 65535) {
                    qVar.n.i(aVar.h('-', TokeniserState.nullChar));
                    return;
                }
                qVar.l(this);
                qVar.i();
                qVar.f90346c = TokeniserState.Data;
            }
        }
    },
    CommentEndDash { // from class: org.jsoup.parser.TokeniserState.48
        @Override // org.jsoup.parser.TokeniserState
        public void read(q qVar, a aVar) {
            char cD = aVar.d();
            if (cD == 0) {
                qVar.m(this);
                j jVar = qVar.n;
                jVar.h('-');
                jVar.h(TokeniserState.replacementChar);
                qVar.f90346c = TokeniserState.Comment;
                return;
            }
            if (cD == '-') {
                qVar.f90346c = TokeniserState.CommentEnd;
                return;
            }
            if (cD == 65535) {
                qVar.l(this);
                qVar.i();
                qVar.f90346c = TokeniserState.Data;
            } else {
                j jVar2 = qVar.n;
                jVar2.h('-');
                jVar2.h(cD);
                qVar.f90346c = TokeniserState.Comment;
            }
        }
    },
    CommentEnd { // from class: org.jsoup.parser.TokeniserState.49
        @Override // org.jsoup.parser.TokeniserState
        public void read(q qVar, a aVar) {
            char cD = aVar.d();
            if (cD == 0) {
                qVar.m(this);
                j jVar = qVar.n;
                jVar.i("--");
                jVar.h(TokeniserState.replacementChar);
                qVar.f90346c = TokeniserState.Comment;
                return;
            }
            if (cD == '!') {
                qVar.m(this);
                qVar.f90346c = TokeniserState.CommentEndBang;
                return;
            }
            if (cD == '-') {
                qVar.m(this);
                qVar.n.h('-');
                return;
            }
            if (cD == '>') {
                qVar.i();
                qVar.f90346c = TokeniserState.Data;
            } else if (cD == 65535) {
                qVar.l(this);
                qVar.i();
                qVar.f90346c = TokeniserState.Data;
            } else {
                qVar.m(this);
                j jVar2 = qVar.n;
                jVar2.i("--");
                jVar2.h(cD);
                qVar.f90346c = TokeniserState.Comment;
            }
        }
    },
    CommentEndBang { // from class: org.jsoup.parser.TokeniserState.50
        @Override // org.jsoup.parser.TokeniserState
        public void read(q qVar, a aVar) {
            char cD = aVar.d();
            if (cD == 0) {
                qVar.m(this);
                j jVar = qVar.n;
                jVar.i("--!");
                jVar.h(TokeniserState.replacementChar);
                qVar.f90346c = TokeniserState.Comment;
                return;
            }
            if (cD == '-') {
                qVar.n.i("--!");
                qVar.f90346c = TokeniserState.CommentEndDash;
                return;
            }
            if (cD == '>') {
                qVar.i();
                qVar.f90346c = TokeniserState.Data;
            } else if (cD == 65535) {
                qVar.l(this);
                qVar.i();
                qVar.f90346c = TokeniserState.Data;
            } else {
                j jVar2 = qVar.n;
                jVar2.i("--!");
                jVar2.h(cD);
                qVar.f90346c = TokeniserState.Comment;
            }
        }
    },
    Doctype { // from class: org.jsoup.parser.TokeniserState.51
        @Override // org.jsoup.parser.TokeniserState
        public void read(q qVar, a aVar) {
            char cD = aVar.d();
            if (cD == '\t' || cD == '\n' || cD == '\f' || cD == '\r' || cD == ' ') {
                qVar.f90346c = TokeniserState.BeforeDoctypeName;
                return;
            }
            if (cD != '>') {
                if (cD != 65535) {
                    qVar.m(this);
                    qVar.f90346c = TokeniserState.BeforeDoctypeName;
                    return;
                }
                qVar.l(this);
            }
            qVar.m(this);
            k kVar = qVar.f90356m;
            kVar.f();
            kVar.f90335f = true;
            qVar.j();
            qVar.f90346c = TokeniserState.Data;
        }
    },
    BeforeDoctypeName { // from class: org.jsoup.parser.TokeniserState.52
        @Override // org.jsoup.parser.TokeniserState
        public void read(q qVar, a aVar) {
            if (aVar.p()) {
                qVar.f90356m.f();
                qVar.f90346c = TokeniserState.DoctypeName;
                return;
            }
            char cD = aVar.d();
            if (cD == 0) {
                qVar.m(this);
                k kVar = qVar.f90356m;
                kVar.f();
                kVar.b.append(TokeniserState.replacementChar);
                qVar.f90346c = TokeniserState.DoctypeName;
                return;
            }
            if (cD != ' ') {
                if (cD == 65535) {
                    qVar.l(this);
                    k kVar2 = qVar.f90356m;
                    kVar2.f();
                    kVar2.f90335f = true;
                    qVar.j();
                    qVar.f90346c = TokeniserState.Data;
                    return;
                }
                if (cD == '\t' || cD == '\n' || cD == '\f' || cD == '\r') {
                    return;
                }
                qVar.f90356m.f();
                qVar.f90356m.b.append(cD);
                qVar.f90346c = TokeniserState.DoctypeName;
            }
        }
    },
    DoctypeName { // from class: org.jsoup.parser.TokeniserState.53
        @Override // org.jsoup.parser.TokeniserState
        public void read(q qVar, a aVar) {
            if (aVar.p()) {
                qVar.f90356m.b.append(aVar.f());
                return;
            }
            char cD = aVar.d();
            if (cD == 0) {
                qVar.m(this);
                qVar.f90356m.b.append(TokeniserState.replacementChar);
                return;
            }
            if (cD != ' ') {
                if (cD == '>') {
                    qVar.j();
                    qVar.f90346c = TokeniserState.Data;
                    return;
                }
                if (cD == 65535) {
                    qVar.l(this);
                    qVar.f90356m.f90335f = true;
                    qVar.j();
                    qVar.f90346c = TokeniserState.Data;
                    return;
                }
                if (cD != '\t' && cD != '\n' && cD != '\f' && cD != '\r') {
                    qVar.f90356m.b.append(cD);
                    return;
                }
            }
            qVar.f90346c = TokeniserState.AfterDoctypeName;
        }
    },
    AfterDoctypeName { // from class: org.jsoup.parser.TokeniserState.54
        @Override // org.jsoup.parser.TokeniserState
        public void read(q qVar, a aVar) {
            if (aVar.k()) {
                qVar.l(this);
                qVar.f90356m.f90335f = true;
                qVar.j();
                qVar.f90346c = TokeniserState.Data;
                return;
            }
            if (aVar.o('\t', '\n', '\r', '\f', SafeJsonPrimitive.NULL_CHAR)) {
                aVar.a();
                return;
            }
            if (aVar.n('>')) {
                qVar.j();
                qVar.a(TokeniserState.Data);
                return;
            }
            if (aVar.m("PUBLIC")) {
                qVar.f90356m.f90332c = "PUBLIC";
                qVar.f90346c = TokeniserState.AfterDoctypePublicKeyword;
            } else if (aVar.m("SYSTEM")) {
                qVar.f90356m.f90332c = "SYSTEM";
                qVar.f90346c = TokeniserState.AfterDoctypeSystemKeyword;
            } else {
                qVar.m(this);
                qVar.f90356m.f90335f = true;
                qVar.a(TokeniserState.BogusDoctype);
            }
        }
    },
    AfterDoctypePublicKeyword { // from class: org.jsoup.parser.TokeniserState.55
        @Override // org.jsoup.parser.TokeniserState
        public void read(q qVar, a aVar) {
            char cD = aVar.d();
            if (cD == '\t' || cD == '\n' || cD == '\f' || cD == '\r' || cD == ' ') {
                qVar.f90346c = TokeniserState.BeforeDoctypePublicIdentifier;
                return;
            }
            if (cD == '\"') {
                qVar.m(this);
                qVar.f90346c = TokeniserState.DoctypePublicIdentifier_doubleQuoted;
                return;
            }
            if (cD == '\'') {
                qVar.m(this);
                qVar.f90346c = TokeniserState.DoctypePublicIdentifier_singleQuoted;
                return;
            }
            if (cD == '>') {
                qVar.m(this);
                qVar.f90356m.f90335f = true;
                qVar.j();
                qVar.f90346c = TokeniserState.Data;
                return;
            }
            if (cD != 65535) {
                qVar.m(this);
                qVar.f90356m.f90335f = true;
                qVar.f90346c = TokeniserState.BogusDoctype;
            } else {
                qVar.l(this);
                qVar.f90356m.f90335f = true;
                qVar.j();
                qVar.f90346c = TokeniserState.Data;
            }
        }
    },
    BeforeDoctypePublicIdentifier { // from class: org.jsoup.parser.TokeniserState.56
        @Override // org.jsoup.parser.TokeniserState
        public void read(q qVar, a aVar) {
            char cD = aVar.d();
            if (cD == '\t' || cD == '\n' || cD == '\f' || cD == '\r' || cD == ' ') {
                return;
            }
            if (cD == '\"') {
                qVar.f90346c = TokeniserState.DoctypePublicIdentifier_doubleQuoted;
                return;
            }
            if (cD == '\'') {
                qVar.f90346c = TokeniserState.DoctypePublicIdentifier_singleQuoted;
                return;
            }
            if (cD == '>') {
                qVar.m(this);
                qVar.f90356m.f90335f = true;
                qVar.j();
                qVar.f90346c = TokeniserState.Data;
                return;
            }
            if (cD != 65535) {
                qVar.m(this);
                qVar.f90356m.f90335f = true;
                qVar.f90346c = TokeniserState.BogusDoctype;
            } else {
                qVar.l(this);
                qVar.f90356m.f90335f = true;
                qVar.j();
                qVar.f90346c = TokeniserState.Data;
            }
        }
    },
    DoctypePublicIdentifier_doubleQuoted { // from class: org.jsoup.parser.TokeniserState.57
        @Override // org.jsoup.parser.TokeniserState
        public void read(q qVar, a aVar) {
            char cD = aVar.d();
            if (cD == 0) {
                qVar.m(this);
                qVar.f90356m.f90333d.append(TokeniserState.replacementChar);
                return;
            }
            if (cD == '\"') {
                qVar.f90346c = TokeniserState.AfterDoctypePublicIdentifier;
                return;
            }
            if (cD == '>') {
                qVar.m(this);
                qVar.f90356m.f90335f = true;
                qVar.j();
                qVar.f90346c = TokeniserState.Data;
                return;
            }
            if (cD != 65535) {
                qVar.f90356m.f90333d.append(cD);
                return;
            }
            qVar.l(this);
            qVar.f90356m.f90335f = true;
            qVar.j();
            qVar.f90346c = TokeniserState.Data;
        }
    },
    DoctypePublicIdentifier_singleQuoted { // from class: org.jsoup.parser.TokeniserState.58
        @Override // org.jsoup.parser.TokeniserState
        public void read(q qVar, a aVar) {
            char cD = aVar.d();
            if (cD == 0) {
                qVar.m(this);
                qVar.f90356m.f90333d.append(TokeniserState.replacementChar);
                return;
            }
            if (cD == '\'') {
                qVar.f90346c = TokeniserState.AfterDoctypePublicIdentifier;
                return;
            }
            if (cD == '>') {
                qVar.m(this);
                qVar.f90356m.f90335f = true;
                qVar.j();
                qVar.f90346c = TokeniserState.Data;
                return;
            }
            if (cD != 65535) {
                qVar.f90356m.f90333d.append(cD);
                return;
            }
            qVar.l(this);
            qVar.f90356m.f90335f = true;
            qVar.j();
            qVar.f90346c = TokeniserState.Data;
        }
    },
    AfterDoctypePublicIdentifier { // from class: org.jsoup.parser.TokeniserState.59
        @Override // org.jsoup.parser.TokeniserState
        public void read(q qVar, a aVar) {
            char cD = aVar.d();
            if (cD == '\t' || cD == '\n' || cD == '\f' || cD == '\r' || cD == ' ') {
                qVar.f90346c = TokeniserState.BetweenDoctypePublicAndSystemIdentifiers;
                return;
            }
            if (cD == '\"') {
                qVar.m(this);
                qVar.f90346c = TokeniserState.DoctypeSystemIdentifier_doubleQuoted;
                return;
            }
            if (cD == '\'') {
                qVar.m(this);
                qVar.f90346c = TokeniserState.DoctypeSystemIdentifier_singleQuoted;
                return;
            }
            if (cD == '>') {
                qVar.j();
                qVar.f90346c = TokeniserState.Data;
            } else if (cD != 65535) {
                qVar.m(this);
                qVar.f90356m.f90335f = true;
                qVar.f90346c = TokeniserState.BogusDoctype;
            } else {
                qVar.l(this);
                qVar.f90356m.f90335f = true;
                qVar.j();
                qVar.f90346c = TokeniserState.Data;
            }
        }
    },
    BetweenDoctypePublicAndSystemIdentifiers { // from class: org.jsoup.parser.TokeniserState.60
        @Override // org.jsoup.parser.TokeniserState
        public void read(q qVar, a aVar) {
            char cD = aVar.d();
            if (cD == '\t' || cD == '\n' || cD == '\f' || cD == '\r' || cD == ' ') {
                return;
            }
            if (cD == '\"') {
                qVar.m(this);
                qVar.f90346c = TokeniserState.DoctypeSystemIdentifier_doubleQuoted;
                return;
            }
            if (cD == '\'') {
                qVar.m(this);
                qVar.f90346c = TokeniserState.DoctypeSystemIdentifier_singleQuoted;
                return;
            }
            if (cD == '>') {
                qVar.j();
                qVar.f90346c = TokeniserState.Data;
            } else if (cD != 65535) {
                qVar.m(this);
                qVar.f90356m.f90335f = true;
                qVar.f90346c = TokeniserState.BogusDoctype;
            } else {
                qVar.l(this);
                qVar.f90356m.f90335f = true;
                qVar.j();
                qVar.f90346c = TokeniserState.Data;
            }
        }
    },
    AfterDoctypeSystemKeyword { // from class: org.jsoup.parser.TokeniserState.61
        @Override // org.jsoup.parser.TokeniserState
        public void read(q qVar, a aVar) {
            char cD = aVar.d();
            if (cD == '\t' || cD == '\n' || cD == '\f' || cD == '\r' || cD == ' ') {
                qVar.f90346c = TokeniserState.BeforeDoctypeSystemIdentifier;
                return;
            }
            if (cD == '\"') {
                qVar.m(this);
                qVar.f90346c = TokeniserState.DoctypeSystemIdentifier_doubleQuoted;
                return;
            }
            if (cD == '\'') {
                qVar.m(this);
                qVar.f90346c = TokeniserState.DoctypeSystemIdentifier_singleQuoted;
                return;
            }
            if (cD == '>') {
                qVar.m(this);
                qVar.f90356m.f90335f = true;
                qVar.j();
                qVar.f90346c = TokeniserState.Data;
                return;
            }
            if (cD != 65535) {
                qVar.m(this);
                qVar.f90356m.f90335f = true;
                qVar.j();
            } else {
                qVar.l(this);
                qVar.f90356m.f90335f = true;
                qVar.j();
                qVar.f90346c = TokeniserState.Data;
            }
        }
    },
    BeforeDoctypeSystemIdentifier { // from class: org.jsoup.parser.TokeniserState.62
        @Override // org.jsoup.parser.TokeniserState
        public void read(q qVar, a aVar) {
            char cD = aVar.d();
            if (cD == '\t' || cD == '\n' || cD == '\f' || cD == '\r' || cD == ' ') {
                return;
            }
            if (cD == '\"') {
                qVar.f90346c = TokeniserState.DoctypeSystemIdentifier_doubleQuoted;
                return;
            }
            if (cD == '\'') {
                qVar.f90346c = TokeniserState.DoctypeSystemIdentifier_singleQuoted;
                return;
            }
            if (cD == '>') {
                qVar.m(this);
                qVar.f90356m.f90335f = true;
                qVar.j();
                qVar.f90346c = TokeniserState.Data;
                return;
            }
            if (cD != 65535) {
                qVar.m(this);
                qVar.f90356m.f90335f = true;
                qVar.f90346c = TokeniserState.BogusDoctype;
            } else {
                qVar.l(this);
                qVar.f90356m.f90335f = true;
                qVar.j();
                qVar.f90346c = TokeniserState.Data;
            }
        }
    },
    DoctypeSystemIdentifier_doubleQuoted { // from class: org.jsoup.parser.TokeniserState.63
        @Override // org.jsoup.parser.TokeniserState
        public void read(q qVar, a aVar) {
            char cD = aVar.d();
            if (cD == 0) {
                qVar.m(this);
                qVar.f90356m.f90334e.append(TokeniserState.replacementChar);
                return;
            }
            if (cD == '\"') {
                qVar.f90346c = TokeniserState.AfterDoctypeSystemIdentifier;
                return;
            }
            if (cD == '>') {
                qVar.m(this);
                qVar.f90356m.f90335f = true;
                qVar.j();
                qVar.f90346c = TokeniserState.Data;
                return;
            }
            if (cD != 65535) {
                qVar.f90356m.f90334e.append(cD);
                return;
            }
            qVar.l(this);
            qVar.f90356m.f90335f = true;
            qVar.j();
            qVar.f90346c = TokeniserState.Data;
        }
    },
    DoctypeSystemIdentifier_singleQuoted { // from class: org.jsoup.parser.TokeniserState.64
        @Override // org.jsoup.parser.TokeniserState
        public void read(q qVar, a aVar) {
            char cD = aVar.d();
            if (cD == 0) {
                qVar.m(this);
                qVar.f90356m.f90334e.append(TokeniserState.replacementChar);
                return;
            }
            if (cD == '\'') {
                qVar.f90346c = TokeniserState.AfterDoctypeSystemIdentifier;
                return;
            }
            if (cD == '>') {
                qVar.m(this);
                qVar.f90356m.f90335f = true;
                qVar.j();
                qVar.f90346c = TokeniserState.Data;
                return;
            }
            if (cD != 65535) {
                qVar.f90356m.f90334e.append(cD);
                return;
            }
            qVar.l(this);
            qVar.f90356m.f90335f = true;
            qVar.j();
            qVar.f90346c = TokeniserState.Data;
        }
    },
    AfterDoctypeSystemIdentifier { // from class: org.jsoup.parser.TokeniserState.65
        @Override // org.jsoup.parser.TokeniserState
        public void read(q qVar, a aVar) {
            char cD = aVar.d();
            if (cD == '\t' || cD == '\n' || cD == '\f' || cD == '\r' || cD == ' ') {
                return;
            }
            if (cD == '>') {
                qVar.j();
                qVar.f90346c = TokeniserState.Data;
            } else if (cD != 65535) {
                qVar.m(this);
                qVar.f90346c = TokeniserState.BogusDoctype;
            } else {
                qVar.l(this);
                qVar.f90356m.f90335f = true;
                qVar.j();
                qVar.f90346c = TokeniserState.Data;
            }
        }
    },
    BogusDoctype { // from class: org.jsoup.parser.TokeniserState.66
        @Override // org.jsoup.parser.TokeniserState
        public void read(q qVar, a aVar) {
            char cD = aVar.d();
            if (cD == '>') {
                qVar.j();
                qVar.f90346c = TokeniserState.Data;
            } else {
                if (cD != 65535) {
                    return;
                }
                qVar.j();
                qVar.f90346c = TokeniserState.Data;
            }
        }
    },
    CdataSection { // from class: org.jsoup.parser.TokeniserState.67
        @Override // org.jsoup.parser.TokeniserState
        public void read(q qVar, a aVar) {
            String strC;
            int iQ = aVar.q("]]>");
            if (iQ != -1) {
                strC = a.c(aVar.f90291a, aVar.f90297h, aVar.f90294e, iQ);
                aVar.f90294e += iQ;
            } else {
                int i2 = aVar.f90292c;
                int i3 = aVar.f90294e;
                if (i2 - i3 < 3) {
                    aVar.b();
                    char[] cArr = aVar.f90291a;
                    String[] strArr = aVar.f90297h;
                    int i4 = aVar.f90294e;
                    strC = a.c(cArr, strArr, i4, aVar.f90292c - i4);
                    aVar.f90294e = aVar.f90292c;
                } else {
                    int i5 = i2 - 2;
                    strC = a.c(aVar.f90291a, aVar.f90297h, i3, i5 - i3);
                    aVar.f90294e = i5;
                }
            }
            qVar.f90351h.append(strC);
            if (aVar.l("]]>") || aVar.k()) {
                String string = qVar.f90351h.toString();
                h hVar = new h();
                hVar.b = string;
                qVar.h(hVar);
                qVar.f90346c = TokeniserState.Data;
            }
        }
    };

    private static final char eof = 65535;
    static final char nullChar = 0;
    static final char[] attributeSingleValueCharsSorted = {nullChar, '&', '\''};
    static final char[] attributeDoubleValueCharsSorted = {nullChar, '\"', '&'};
    static final char[] attributeNameCharsSorted = {nullChar, '\t', '\n', '\f', '\r', SafeJsonPrimitive.NULL_CHAR, '\"', '\'', IOUtils.DIR_SEPARATOR_UNIX, '<', '=', '>'};
    static final char[] attributeValueUnquoted = {nullChar, '\t', '\n', '\f', '\r', SafeJsonPrimitive.NULL_CHAR, '\"', '&', '\'', '<', '=', '>', '`'};
    private static final char replacementChar = 65533;
    private static final String replacementStr = String.valueOf(replacementChar);

    /* JADX INFO: Access modifiers changed from: private */
    public static void handleDataDoubleEscapeTag(q qVar, a aVar, TokeniserState tokeniserState, TokeniserState tokeniserState2) {
        if (aVar.p()) {
            String strF = aVar.f();
            qVar.f90351h.append(strF);
            qVar.g(strF);
            return;
        }
        char cD = aVar.d();
        if (cD != '\t' && cD != '\n' && cD != '\f' && cD != '\r' && cD != ' ' && cD != '/' && cD != '>') {
            aVar.t();
            qVar.f90346c = tokeniserState2;
        } else {
            if (qVar.f90351h.toString().equals("script")) {
                qVar.f90346c = tokeniserState;
            } else {
                qVar.f90346c = tokeniserState2;
            }
            qVar.f(cD);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void handleDataEndTag(q qVar, a aVar, TokeniserState tokeniserState) {
        if (aVar.p()) {
            String strF = aVar.f();
            qVar.f90352i.l(strF);
            qVar.f90351h.append(strF);
            return;
        }
        boolean zN = qVar.n();
        StringBuilder sb = qVar.f90351h;
        if (zN && !aVar.k()) {
            char cD = aVar.d();
            if (cD == '\t' || cD == '\n' || cD == '\f' || cD == '\r' || cD == ' ') {
                qVar.f90346c = BeforeAttributeName;
                return;
            }
            if (cD == '/') {
                qVar.f90346c = SelfClosingStartTag;
                return;
            } else {
                if (cD == '>') {
                    qVar.k();
                    qVar.f90346c = Data;
                    return;
                }
                sb.append(cD);
            }
        }
        qVar.g("</".concat(sb.toString()));
        qVar.f90346c = tokeniserState;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void readCharRef(q qVar, TokeniserState tokeniserState) {
        int[] iArrC = qVar.c(null, false);
        if (iArrC == null) {
            qVar.f('&');
        } else {
            qVar.g(new String(iArrC, 0, iArrC.length));
        }
        qVar.f90346c = tokeniserState;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void readEndTag(q qVar, a aVar, TokeniserState tokeniserState, TokeniserState tokeniserState2) {
        if (aVar.p()) {
            qVar.d(false);
            qVar.f90346c = tokeniserState;
        } else {
            qVar.g("</");
            qVar.f90346c = tokeniserState2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void readRawData(q qVar, a aVar, TokeniserState tokeniserState, TokeniserState tokeniserState2) {
        char cJ = aVar.j();
        if (cJ == 0) {
            qVar.m(tokeniserState);
            aVar.a();
            qVar.f(replacementChar);
            return;
        }
        if (cJ == '<') {
            qVar.a(tokeniserState2);
            return;
        }
        if (cJ == 65535) {
            qVar.h(new l());
            return;
        }
        int i2 = aVar.f90294e;
        int i3 = aVar.f90292c;
        char[] cArr = aVar.f90291a;
        int i4 = i2;
        while (i4 < i3) {
            char c2 = cArr[i4];
            if (c2 == 0 || c2 == '<') {
                break;
            } else {
                i4++;
            }
        }
        aVar.f90294e = i4;
        qVar.g(i4 > i2 ? a.c(aVar.f90291a, aVar.f90297h, i2, i4 - i2) : "");
    }

    public abstract void read(q qVar, a aVar);
}
