package org.xtext.example.mydsl.parser.antlr.internal;

// Hack: Use our own Lexer superclass by means of import. 
// Currently there is no other way to specify the superclass for the lexer.
import org.eclipse.xtext.parser.antlr.Lexer;


import org.antlr.runtime.*;
import java.util.Stack;
import java.util.List;
import java.util.ArrayList;

@SuppressWarnings("all")
public class InternalMyDslLexer extends Lexer {
    public static final int T__50=50;
    public static final int T__19=19;
    public static final int T__15=15;
    public static final int T__16=16;
    public static final int T__17=17;
    public static final int T__18=18;
    public static final int T__55=55;
    public static final int T__56=56;
    public static final int T__13=13;
    public static final int T__57=57;
    public static final int T__14=14;
    public static final int T__51=51;
    public static final int T__52=52;
    public static final int T__53=53;
    public static final int T__54=54;
    public static final int RULE_ID=7;
    public static final int T__26=26;
    public static final int T__27=27;
    public static final int T__28=28;
    public static final int RULE_INT=5;
    public static final int T__29=29;
    public static final int T__22=22;
    public static final int RULE_ML_COMMENT=9;
    public static final int T__23=23;
    public static final int T__24=24;
    public static final int T__25=25;
    public static final int T__20=20;
    public static final int T__21=21;
    public static final int RULE_IDENTIFIER=4;
    public static final int RULE_STRING=8;
    public static final int RULE_SL_COMMENT=10;
    public static final int RULE_QUOTED_STRING=6;
    public static final int T__37=37;
    public static final int T__38=38;
    public static final int T__39=39;
    public static final int T__33=33;
    public static final int T__34=34;
    public static final int T__35=35;
    public static final int T__36=36;
    public static final int EOF=-1;
    public static final int T__30=30;
    public static final int T__31=31;
    public static final int T__32=32;
    public static final int RULE_WS=11;
    public static final int RULE_ANY_OTHER=12;
    public static final int T__48=48;
    public static final int T__49=49;
    public static final int T__44=44;
    public static final int T__45=45;
    public static final int T__46=46;
    public static final int T__47=47;
    public static final int T__40=40;
    public static final int T__41=41;
    public static final int T__42=42;
    public static final int T__43=43;

    // delegates
    // delegators

    public InternalMyDslLexer() {;} 
    public InternalMyDslLexer(CharStream input) {
        this(input, new RecognizerSharedState());
    }
    public InternalMyDslLexer(CharStream input, RecognizerSharedState state) {
        super(input,state);

    }
    public String getGrammarFileName() { return "InternalMyDsl.g"; }

    // $ANTLR start "T__13"
    public final void mT__13() throws RecognitionException {
        try {
            int _type = T__13;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalMyDsl.g:11:7: ( '{' )
            // InternalMyDsl.g:11:9: '{'
            {
            match('{'); 

            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "T__13"

    // $ANTLR start "T__14"
    public final void mT__14() throws RecognitionException {
        try {
            int _type = T__14;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalMyDsl.g:12:7: ( '}' )
            // InternalMyDsl.g:12:9: '}'
            {
            match('}'); 

            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "T__14"

    // $ANTLR start "T__15"
    public final void mT__15() throws RecognitionException {
        try {
            int _type = T__15;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalMyDsl.g:13:7: ( 'DEFINITIONS' )
            // InternalMyDsl.g:13:9: 'DEFINITIONS'
            {
            match("DEFINITIONS"); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "T__15"

    // $ANTLR start "T__16"
    public final void mT__16() throws RecognitionException {
        try {
            int _type = T__16;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalMyDsl.g:14:7: ( '::=' )
            // InternalMyDsl.g:14:9: '::='
            {
            match("::="); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "T__16"

    // $ANTLR start "T__17"
    public final void mT__17() throws RecognitionException {
        try {
            int _type = T__17;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalMyDsl.g:15:7: ( 'BEGIN' )
            // InternalMyDsl.g:15:9: 'BEGIN'
            {
            match("BEGIN"); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "T__17"

    // $ANTLR start "T__18"
    public final void mT__18() throws RecognitionException {
        try {
            int _type = T__18;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalMyDsl.g:16:7: ( 'END' )
            // InternalMyDsl.g:16:9: 'END'
            {
            match("END"); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "T__18"

    // $ANTLR start "T__19"
    public final void mT__19() throws RecognitionException {
        try {
            int _type = T__19;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalMyDsl.g:17:7: ( 'IMPORTS' )
            // InternalMyDsl.g:17:9: 'IMPORTS'
            {
            match("IMPORTS"); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "T__19"

    // $ANTLR start "T__20"
    public final void mT__20() throws RecognitionException {
        try {
            int _type = T__20;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalMyDsl.g:18:7: ( ',' )
            // InternalMyDsl.g:18:9: ','
            {
            match(','); 

            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "T__20"

    // $ANTLR start "T__21"
    public final void mT__21() throws RecognitionException {
        try {
            int _type = T__21;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalMyDsl.g:19:7: ( 'FROM' )
            // InternalMyDsl.g:19:9: 'FROM'
            {
            match("FROM"); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "T__21"

    // $ANTLR start "T__22"
    public final void mT__22() throws RecognitionException {
        try {
            int _type = T__22;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalMyDsl.g:20:7: ( 'INTEGER' )
            // InternalMyDsl.g:20:9: 'INTEGER'
            {
            match("INTEGER"); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "T__22"

    // $ANTLR start "T__23"
    public final void mT__23() throws RecognitionException {
        try {
            int _type = T__23;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalMyDsl.g:21:7: ( 'OCTET' )
            // InternalMyDsl.g:21:9: 'OCTET'
            {
            match("OCTET"); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "T__23"

    // $ANTLR start "T__24"
    public final void mT__24() throws RecognitionException {
        try {
            int _type = T__24;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalMyDsl.g:22:7: ( 'STRING' )
            // InternalMyDsl.g:22:9: 'STRING'
            {
            match("STRING"); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "T__24"

    // $ANTLR start "T__25"
    public final void mT__25() throws RecognitionException {
        try {
            int _type = T__25;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalMyDsl.g:23:7: ( 'OBJECT' )
            // InternalMyDsl.g:23:9: 'OBJECT'
            {
            match("OBJECT"); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "T__25"

    // $ANTLR start "T__26"
    public final void mT__26() throws RecognitionException {
        try {
            int _type = T__26;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalMyDsl.g:24:7: ( 'IDENTIFIER' )
            // InternalMyDsl.g:24:9: 'IDENTIFIER'
            {
            match("IDENTIFIER"); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "T__26"

    // $ANTLR start "T__27"
    public final void mT__27() throws RecognitionException {
        try {
            int _type = T__27;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalMyDsl.g:25:7: ( 'BOOLEAN' )
            // InternalMyDsl.g:25:9: 'BOOLEAN'
            {
            match("BOOLEAN"); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "T__27"

    // $ANTLR start "T__28"
    public final void mT__28() throws RecognitionException {
        try {
            int _type = T__28;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalMyDsl.g:26:7: ( 'NULL' )
            // InternalMyDsl.g:26:9: 'NULL'
            {
            match("NULL"); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "T__28"

    // $ANTLR start "T__29"
    public final void mT__29() throws RecognitionException {
        try {
            int _type = T__29;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalMyDsl.g:27:7: ( 'IpAddress' )
            // InternalMyDsl.g:27:9: 'IpAddress'
            {
            match("IpAddress"); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "T__29"

    // $ANTLR start "T__30"
    public final void mT__30() throws RecognitionException {
        try {
            int _type = T__30;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalMyDsl.g:28:7: ( 'Counter32' )
            // InternalMyDsl.g:28:9: 'Counter32'
            {
            match("Counter32"); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "T__30"

    // $ANTLR start "T__31"
    public final void mT__31() throws RecognitionException {
        try {
            int _type = T__31;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalMyDsl.g:29:7: ( 'Gauge32' )
            // InternalMyDsl.g:29:9: 'Gauge32'
            {
            match("Gauge32"); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "T__31"

    // $ANTLR start "T__32"
    public final void mT__32() throws RecognitionException {
        try {
            int _type = T__32;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalMyDsl.g:30:7: ( 'TimeTicks' )
            // InternalMyDsl.g:30:9: 'TimeTicks'
            {
            match("TimeTicks"); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "T__32"

    // $ANTLR start "T__33"
    public final void mT__33() throws RecognitionException {
        try {
            int _type = T__33;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalMyDsl.g:31:7: ( 'Opaque' )
            // InternalMyDsl.g:31:9: 'Opaque'
            {
            match("Opaque"); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "T__33"

    // $ANTLR start "T__34"
    public final void mT__34() throws RecognitionException {
        try {
            int _type = T__34;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalMyDsl.g:32:7: ( 'SEQUENCE' )
            // InternalMyDsl.g:32:9: 'SEQUENCE'
            {
            match("SEQUENCE"); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "T__34"

    // $ANTLR start "T__35"
    public final void mT__35() throws RecognitionException {
        try {
            int _type = T__35;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalMyDsl.g:33:7: ( 'OF' )
            // InternalMyDsl.g:33:9: 'OF'
            {
            match("OF"); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "T__35"

    // $ANTLR start "T__36"
    public final void mT__36() throws RecognitionException {
        try {
            int _type = T__36;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalMyDsl.g:34:7: ( 'CHOICE' )
            // InternalMyDsl.g:34:9: 'CHOICE'
            {
            match("CHOICE"); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "T__36"

    // $ANTLR start "T__37"
    public final void mT__37() throws RecognitionException {
        try {
            int _type = T__37;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalMyDsl.g:35:7: ( 'MODULE-IDENTITY' )
            // InternalMyDsl.g:35:9: 'MODULE-IDENTITY'
            {
            match("MODULE-IDENTITY"); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "T__37"

    // $ANTLR start "T__38"
    public final void mT__38() throws RecognitionException {
        try {
            int _type = T__38;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalMyDsl.g:36:7: ( 'LAST-UPDATED' )
            // InternalMyDsl.g:36:9: 'LAST-UPDATED'
            {
            match("LAST-UPDATED"); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "T__38"

    // $ANTLR start "T__39"
    public final void mT__39() throws RecognitionException {
        try {
            int _type = T__39;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalMyDsl.g:37:7: ( 'ORGANIZATION' )
            // InternalMyDsl.g:37:9: 'ORGANIZATION'
            {
            match("ORGANIZATION"); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "T__39"

    // $ANTLR start "T__40"
    public final void mT__40() throws RecognitionException {
        try {
            int _type = T__40;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalMyDsl.g:38:7: ( 'CONTACT-INFO' )
            // InternalMyDsl.g:38:9: 'CONTACT-INFO'
            {
            match("CONTACT-INFO"); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "T__40"

    // $ANTLR start "T__41"
    public final void mT__41() throws RecognitionException {
        try {
            int _type = T__41;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalMyDsl.g:39:7: ( 'DESCRIPTION' )
            // InternalMyDsl.g:39:9: 'DESCRIPTION'
            {
            match("DESCRIPTION"); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "T__41"

    // $ANTLR start "T__42"
    public final void mT__42() throws RecognitionException {
        try {
            int _type = T__42;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalMyDsl.g:40:7: ( 'OBJECT-TYPE' )
            // InternalMyDsl.g:40:9: 'OBJECT-TYPE'
            {
            match("OBJECT-TYPE"); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "T__42"

    // $ANTLR start "T__43"
    public final void mT__43() throws RecognitionException {
        try {
            int _type = T__43;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalMyDsl.g:41:7: ( 'SYNTAX' )
            // InternalMyDsl.g:41:9: 'SYNTAX'
            {
            match("SYNTAX"); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "T__43"

    // $ANTLR start "T__44"
    public final void mT__44() throws RecognitionException {
        try {
            int _type = T__44;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalMyDsl.g:42:7: ( 'UNITS' )
            // InternalMyDsl.g:42:9: 'UNITS'
            {
            match("UNITS"); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "T__44"

    // $ANTLR start "T__45"
    public final void mT__45() throws RecognitionException {
        try {
            int _type = T__45;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalMyDsl.g:43:7: ( 'MAX-ACCESS' )
            // InternalMyDsl.g:43:9: 'MAX-ACCESS'
            {
            match("MAX-ACCESS"); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "T__45"

    // $ANTLR start "T__46"
    public final void mT__46() throws RecognitionException {
        try {
            int _type = T__46;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalMyDsl.g:44:7: ( 'STATUS' )
            // InternalMyDsl.g:44:9: 'STATUS'
            {
            match("STATUS"); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "T__46"

    // $ANTLR start "T__47"
    public final void mT__47() throws RecognitionException {
        try {
            int _type = T__47;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalMyDsl.g:45:7: ( 'REFERENCE' )
            // InternalMyDsl.g:45:9: 'REFERENCE'
            {
            match("REFERENCE"); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "T__47"

    // $ANTLR start "T__48"
    public final void mT__48() throws RecognitionException {
        try {
            int _type = T__48;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalMyDsl.g:46:7: ( 'IDENTITY' )
            // InternalMyDsl.g:46:9: 'IDENTITY'
            {
            match("IDENTITY"); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "T__48"

    // $ANTLR start "T__49"
    public final void mT__49() throws RecognitionException {
        try {
            int _type = T__49;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalMyDsl.g:47:7: ( 'REVISION' )
            // InternalMyDsl.g:47:9: 'REVISION'
            {
            match("REVISION"); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "T__49"

    // $ANTLR start "T__50"
    public final void mT__50() throws RecognitionException {
        try {
            int _type = T__50;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalMyDsl.g:48:7: ( 'not-accessible' )
            // InternalMyDsl.g:48:9: 'not-accessible'
            {
            match("not-accessible"); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "T__50"

    // $ANTLR start "T__51"
    public final void mT__51() throws RecognitionException {
        try {
            int _type = T__51;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalMyDsl.g:49:7: ( 'accessible-for-notify' )
            // InternalMyDsl.g:49:9: 'accessible-for-notify'
            {
            match("accessible-for-notify"); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "T__51"

    // $ANTLR start "T__52"
    public final void mT__52() throws RecognitionException {
        try {
            int _type = T__52;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalMyDsl.g:50:7: ( 'read-only' )
            // InternalMyDsl.g:50:9: 'read-only'
            {
            match("read-only"); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "T__52"

    // $ANTLR start "T__53"
    public final void mT__53() throws RecognitionException {
        try {
            int _type = T__53;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalMyDsl.g:51:7: ( 'read-write' )
            // InternalMyDsl.g:51:9: 'read-write'
            {
            match("read-write"); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "T__53"

    // $ANTLR start "T__54"
    public final void mT__54() throws RecognitionException {
        try {
            int _type = T__54;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalMyDsl.g:52:7: ( 'read-create' )
            // InternalMyDsl.g:52:9: 'read-create'
            {
            match("read-create"); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "T__54"

    // $ANTLR start "T__55"
    public final void mT__55() throws RecognitionException {
        try {
            int _type = T__55;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalMyDsl.g:53:7: ( 'current' )
            // InternalMyDsl.g:53:9: 'current'
            {
            match("current"); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "T__55"

    // $ANTLR start "T__56"
    public final void mT__56() throws RecognitionException {
        try {
            int _type = T__56;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalMyDsl.g:54:7: ( 'deprecated' )
            // InternalMyDsl.g:54:9: 'deprecated'
            {
            match("deprecated"); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "T__56"

    // $ANTLR start "T__57"
    public final void mT__57() throws RecognitionException {
        try {
            int _type = T__57;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalMyDsl.g:55:7: ( 'obsolete' )
            // InternalMyDsl.g:55:9: 'obsolete'
            {
            match("obsolete"); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "T__57"

    // $ANTLR start "RULE_IDENTIFIER"
    public final void mRULE_IDENTIFIER() throws RecognitionException {
        try {
            int _type = RULE_IDENTIFIER;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalMyDsl.g:2054:17: ( ( 'a' .. 'z' | 'A' .. 'Z' ) ( 'a' .. 'z' | 'A' .. 'Z' | '0' .. '9' | '-' | '_' )* )
            // InternalMyDsl.g:2054:19: ( 'a' .. 'z' | 'A' .. 'Z' ) ( 'a' .. 'z' | 'A' .. 'Z' | '0' .. '9' | '-' | '_' )*
            {
            if ( (input.LA(1)>='A' && input.LA(1)<='Z')||(input.LA(1)>='a' && input.LA(1)<='z') ) {
                input.consume();

            }
            else {
                MismatchedSetException mse = new MismatchedSetException(null,input);
                recover(mse);
                throw mse;}

            // InternalMyDsl.g:2054:39: ( 'a' .. 'z' | 'A' .. 'Z' | '0' .. '9' | '-' | '_' )*
            loop1:
            do {
                int alt1=2;
                int LA1_0 = input.LA(1);

                if ( (LA1_0=='-'||(LA1_0>='0' && LA1_0<='9')||(LA1_0>='A' && LA1_0<='Z')||LA1_0=='_'||(LA1_0>='a' && LA1_0<='z')) ) {
                    alt1=1;
                }


                switch (alt1) {
            	case 1 :
            	    // InternalMyDsl.g:
            	    {
            	    if ( input.LA(1)=='-'||(input.LA(1)>='0' && input.LA(1)<='9')||(input.LA(1)>='A' && input.LA(1)<='Z')||input.LA(1)=='_'||(input.LA(1)>='a' && input.LA(1)<='z') ) {
            	        input.consume();

            	    }
            	    else {
            	        MismatchedSetException mse = new MismatchedSetException(null,input);
            	        recover(mse);
            	        throw mse;}


            	    }
            	    break;

            	default :
            	    break loop1;
                }
            } while (true);


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "RULE_IDENTIFIER"

    // $ANTLR start "RULE_QUOTED_STRING"
    public final void mRULE_QUOTED_STRING() throws RecognitionException {
        try {
            int _type = RULE_QUOTED_STRING;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalMyDsl.g:2056:20: ( '\"' ( '\\\\' ( '\"' | '\\\\' ) | ~ ( ( '\\\\' | '\"' ) ) )* '\"' )
            // InternalMyDsl.g:2056:22: '\"' ( '\\\\' ( '\"' | '\\\\' ) | ~ ( ( '\\\\' | '\"' ) ) )* '\"'
            {
            match('\"'); 
            // InternalMyDsl.g:2056:26: ( '\\\\' ( '\"' | '\\\\' ) | ~ ( ( '\\\\' | '\"' ) ) )*
            loop2:
            do {
                int alt2=3;
                int LA2_0 = input.LA(1);

                if ( (LA2_0=='\\') ) {
                    alt2=1;
                }
                else if ( ((LA2_0>='\u0000' && LA2_0<='!')||(LA2_0>='#' && LA2_0<='[')||(LA2_0>=']' && LA2_0<='\uFFFF')) ) {
                    alt2=2;
                }


                switch (alt2) {
            	case 1 :
            	    // InternalMyDsl.g:2056:27: '\\\\' ( '\"' | '\\\\' )
            	    {
            	    match('\\'); 
            	    if ( input.LA(1)=='\"'||input.LA(1)=='\\' ) {
            	        input.consume();

            	    }
            	    else {
            	        MismatchedSetException mse = new MismatchedSetException(null,input);
            	        recover(mse);
            	        throw mse;}


            	    }
            	    break;
            	case 2 :
            	    // InternalMyDsl.g:2056:43: ~ ( ( '\\\\' | '\"' ) )
            	    {
            	    if ( (input.LA(1)>='\u0000' && input.LA(1)<='!')||(input.LA(1)>='#' && input.LA(1)<='[')||(input.LA(1)>=']' && input.LA(1)<='\uFFFF') ) {
            	        input.consume();

            	    }
            	    else {
            	        MismatchedSetException mse = new MismatchedSetException(null,input);
            	        recover(mse);
            	        throw mse;}


            	    }
            	    break;

            	default :
            	    break loop2;
                }
            } while (true);

            match('\"'); 

            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "RULE_QUOTED_STRING"

    // $ANTLR start "RULE_ID"
    public final void mRULE_ID() throws RecognitionException {
        try {
            int _type = RULE_ID;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalMyDsl.g:2058:9: ( ( '^' )? ( 'a' .. 'z' | 'A' .. 'Z' | '_' ) ( 'a' .. 'z' | 'A' .. 'Z' | '_' | '0' .. '9' )* )
            // InternalMyDsl.g:2058:11: ( '^' )? ( 'a' .. 'z' | 'A' .. 'Z' | '_' ) ( 'a' .. 'z' | 'A' .. 'Z' | '_' | '0' .. '9' )*
            {
            // InternalMyDsl.g:2058:11: ( '^' )?
            int alt3=2;
            int LA3_0 = input.LA(1);

            if ( (LA3_0=='^') ) {
                alt3=1;
            }
            switch (alt3) {
                case 1 :
                    // InternalMyDsl.g:2058:11: '^'
                    {
                    match('^'); 

                    }
                    break;

            }

            if ( (input.LA(1)>='A' && input.LA(1)<='Z')||input.LA(1)=='_'||(input.LA(1)>='a' && input.LA(1)<='z') ) {
                input.consume();

            }
            else {
                MismatchedSetException mse = new MismatchedSetException(null,input);
                recover(mse);
                throw mse;}

            // InternalMyDsl.g:2058:40: ( 'a' .. 'z' | 'A' .. 'Z' | '_' | '0' .. '9' )*
            loop4:
            do {
                int alt4=2;
                int LA4_0 = input.LA(1);

                if ( ((LA4_0>='0' && LA4_0<='9')||(LA4_0>='A' && LA4_0<='Z')||LA4_0=='_'||(LA4_0>='a' && LA4_0<='z')) ) {
                    alt4=1;
                }


                switch (alt4) {
            	case 1 :
            	    // InternalMyDsl.g:
            	    {
            	    if ( (input.LA(1)>='0' && input.LA(1)<='9')||(input.LA(1)>='A' && input.LA(1)<='Z')||input.LA(1)=='_'||(input.LA(1)>='a' && input.LA(1)<='z') ) {
            	        input.consume();

            	    }
            	    else {
            	        MismatchedSetException mse = new MismatchedSetException(null,input);
            	        recover(mse);
            	        throw mse;}


            	    }
            	    break;

            	default :
            	    break loop4;
                }
            } while (true);


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "RULE_ID"

    // $ANTLR start "RULE_INT"
    public final void mRULE_INT() throws RecognitionException {
        try {
            int _type = RULE_INT;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalMyDsl.g:2060:10: ( ( '0' .. '9' )+ )
            // InternalMyDsl.g:2060:12: ( '0' .. '9' )+
            {
            // InternalMyDsl.g:2060:12: ( '0' .. '9' )+
            int cnt5=0;
            loop5:
            do {
                int alt5=2;
                int LA5_0 = input.LA(1);

                if ( ((LA5_0>='0' && LA5_0<='9')) ) {
                    alt5=1;
                }


                switch (alt5) {
            	case 1 :
            	    // InternalMyDsl.g:2060:13: '0' .. '9'
            	    {
            	    matchRange('0','9'); 

            	    }
            	    break;

            	default :
            	    if ( cnt5 >= 1 ) break loop5;
                        EarlyExitException eee =
                            new EarlyExitException(5, input);
                        throw eee;
                }
                cnt5++;
            } while (true);


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "RULE_INT"

    // $ANTLR start "RULE_STRING"
    public final void mRULE_STRING() throws RecognitionException {
        try {
            int _type = RULE_STRING;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalMyDsl.g:2062:13: ( ( '\"' ( '\\\\' . | ~ ( ( '\\\\' | '\"' ) ) )* '\"' | '\\'' ( '\\\\' . | ~ ( ( '\\\\' | '\\'' ) ) )* '\\'' ) )
            // InternalMyDsl.g:2062:15: ( '\"' ( '\\\\' . | ~ ( ( '\\\\' | '\"' ) ) )* '\"' | '\\'' ( '\\\\' . | ~ ( ( '\\\\' | '\\'' ) ) )* '\\'' )
            {
            // InternalMyDsl.g:2062:15: ( '\"' ( '\\\\' . | ~ ( ( '\\\\' | '\"' ) ) )* '\"' | '\\'' ( '\\\\' . | ~ ( ( '\\\\' | '\\'' ) ) )* '\\'' )
            int alt8=2;
            int LA8_0 = input.LA(1);

            if ( (LA8_0=='\"') ) {
                alt8=1;
            }
            else if ( (LA8_0=='\'') ) {
                alt8=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 8, 0, input);

                throw nvae;
            }
            switch (alt8) {
                case 1 :
                    // InternalMyDsl.g:2062:16: '\"' ( '\\\\' . | ~ ( ( '\\\\' | '\"' ) ) )* '\"'
                    {
                    match('\"'); 
                    // InternalMyDsl.g:2062:20: ( '\\\\' . | ~ ( ( '\\\\' | '\"' ) ) )*
                    loop6:
                    do {
                        int alt6=3;
                        int LA6_0 = input.LA(1);

                        if ( (LA6_0=='\\') ) {
                            alt6=1;
                        }
                        else if ( ((LA6_0>='\u0000' && LA6_0<='!')||(LA6_0>='#' && LA6_0<='[')||(LA6_0>=']' && LA6_0<='\uFFFF')) ) {
                            alt6=2;
                        }


                        switch (alt6) {
                    	case 1 :
                    	    // InternalMyDsl.g:2062:21: '\\\\' .
                    	    {
                    	    match('\\'); 
                    	    matchAny(); 

                    	    }
                    	    break;
                    	case 2 :
                    	    // InternalMyDsl.g:2062:28: ~ ( ( '\\\\' | '\"' ) )
                    	    {
                    	    if ( (input.LA(1)>='\u0000' && input.LA(1)<='!')||(input.LA(1)>='#' && input.LA(1)<='[')||(input.LA(1)>=']' && input.LA(1)<='\uFFFF') ) {
                    	        input.consume();

                    	    }
                    	    else {
                    	        MismatchedSetException mse = new MismatchedSetException(null,input);
                    	        recover(mse);
                    	        throw mse;}


                    	    }
                    	    break;

                    	default :
                    	    break loop6;
                        }
                    } while (true);

                    match('\"'); 

                    }
                    break;
                case 2 :
                    // InternalMyDsl.g:2062:48: '\\'' ( '\\\\' . | ~ ( ( '\\\\' | '\\'' ) ) )* '\\''
                    {
                    match('\''); 
                    // InternalMyDsl.g:2062:53: ( '\\\\' . | ~ ( ( '\\\\' | '\\'' ) ) )*
                    loop7:
                    do {
                        int alt7=3;
                        int LA7_0 = input.LA(1);

                        if ( (LA7_0=='\\') ) {
                            alt7=1;
                        }
                        else if ( ((LA7_0>='\u0000' && LA7_0<='&')||(LA7_0>='(' && LA7_0<='[')||(LA7_0>=']' && LA7_0<='\uFFFF')) ) {
                            alt7=2;
                        }


                        switch (alt7) {
                    	case 1 :
                    	    // InternalMyDsl.g:2062:54: '\\\\' .
                    	    {
                    	    match('\\'); 
                    	    matchAny(); 

                    	    }
                    	    break;
                    	case 2 :
                    	    // InternalMyDsl.g:2062:61: ~ ( ( '\\\\' | '\\'' ) )
                    	    {
                    	    if ( (input.LA(1)>='\u0000' && input.LA(1)<='&')||(input.LA(1)>='(' && input.LA(1)<='[')||(input.LA(1)>=']' && input.LA(1)<='\uFFFF') ) {
                    	        input.consume();

                    	    }
                    	    else {
                    	        MismatchedSetException mse = new MismatchedSetException(null,input);
                    	        recover(mse);
                    	        throw mse;}


                    	    }
                    	    break;

                    	default :
                    	    break loop7;
                        }
                    } while (true);

                    match('\''); 

                    }
                    break;

            }


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "RULE_STRING"

    // $ANTLR start "RULE_ML_COMMENT"
    public final void mRULE_ML_COMMENT() throws RecognitionException {
        try {
            int _type = RULE_ML_COMMENT;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalMyDsl.g:2064:17: ( '/*' ( options {greedy=false; } : . )* '*/' )
            // InternalMyDsl.g:2064:19: '/*' ( options {greedy=false; } : . )* '*/'
            {
            match("/*"); 

            // InternalMyDsl.g:2064:24: ( options {greedy=false; } : . )*
            loop9:
            do {
                int alt9=2;
                int LA9_0 = input.LA(1);

                if ( (LA9_0=='*') ) {
                    int LA9_1 = input.LA(2);

                    if ( (LA9_1=='/') ) {
                        alt9=2;
                    }
                    else if ( ((LA9_1>='\u0000' && LA9_1<='.')||(LA9_1>='0' && LA9_1<='\uFFFF')) ) {
                        alt9=1;
                    }


                }
                else if ( ((LA9_0>='\u0000' && LA9_0<=')')||(LA9_0>='+' && LA9_0<='\uFFFF')) ) {
                    alt9=1;
                }


                switch (alt9) {
            	case 1 :
            	    // InternalMyDsl.g:2064:52: .
            	    {
            	    matchAny(); 

            	    }
            	    break;

            	default :
            	    break loop9;
                }
            } while (true);

            match("*/"); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "RULE_ML_COMMENT"

    // $ANTLR start "RULE_SL_COMMENT"
    public final void mRULE_SL_COMMENT() throws RecognitionException {
        try {
            int _type = RULE_SL_COMMENT;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalMyDsl.g:2066:17: ( '//' (~ ( ( '\\n' | '\\r' ) ) )* ( ( '\\r' )? '\\n' )? )
            // InternalMyDsl.g:2066:19: '//' (~ ( ( '\\n' | '\\r' ) ) )* ( ( '\\r' )? '\\n' )?
            {
            match("//"); 

            // InternalMyDsl.g:2066:24: (~ ( ( '\\n' | '\\r' ) ) )*
            loop10:
            do {
                int alt10=2;
                int LA10_0 = input.LA(1);

                if ( ((LA10_0>='\u0000' && LA10_0<='\t')||(LA10_0>='\u000B' && LA10_0<='\f')||(LA10_0>='\u000E' && LA10_0<='\uFFFF')) ) {
                    alt10=1;
                }


                switch (alt10) {
            	case 1 :
            	    // InternalMyDsl.g:2066:24: ~ ( ( '\\n' | '\\r' ) )
            	    {
            	    if ( (input.LA(1)>='\u0000' && input.LA(1)<='\t')||(input.LA(1)>='\u000B' && input.LA(1)<='\f')||(input.LA(1)>='\u000E' && input.LA(1)<='\uFFFF') ) {
            	        input.consume();

            	    }
            	    else {
            	        MismatchedSetException mse = new MismatchedSetException(null,input);
            	        recover(mse);
            	        throw mse;}


            	    }
            	    break;

            	default :
            	    break loop10;
                }
            } while (true);

            // InternalMyDsl.g:2066:40: ( ( '\\r' )? '\\n' )?
            int alt12=2;
            int LA12_0 = input.LA(1);

            if ( (LA12_0=='\n'||LA12_0=='\r') ) {
                alt12=1;
            }
            switch (alt12) {
                case 1 :
                    // InternalMyDsl.g:2066:41: ( '\\r' )? '\\n'
                    {
                    // InternalMyDsl.g:2066:41: ( '\\r' )?
                    int alt11=2;
                    int LA11_0 = input.LA(1);

                    if ( (LA11_0=='\r') ) {
                        alt11=1;
                    }
                    switch (alt11) {
                        case 1 :
                            // InternalMyDsl.g:2066:41: '\\r'
                            {
                            match('\r'); 

                            }
                            break;

                    }

                    match('\n'); 

                    }
                    break;

            }


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "RULE_SL_COMMENT"

    // $ANTLR start "RULE_WS"
    public final void mRULE_WS() throws RecognitionException {
        try {
            int _type = RULE_WS;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalMyDsl.g:2068:9: ( ( ' ' | '\\t' | '\\r' | '\\n' )+ )
            // InternalMyDsl.g:2068:11: ( ' ' | '\\t' | '\\r' | '\\n' )+
            {
            // InternalMyDsl.g:2068:11: ( ' ' | '\\t' | '\\r' | '\\n' )+
            int cnt13=0;
            loop13:
            do {
                int alt13=2;
                int LA13_0 = input.LA(1);

                if ( ((LA13_0>='\t' && LA13_0<='\n')||LA13_0=='\r'||LA13_0==' ') ) {
                    alt13=1;
                }


                switch (alt13) {
            	case 1 :
            	    // InternalMyDsl.g:
            	    {
            	    if ( (input.LA(1)>='\t' && input.LA(1)<='\n')||input.LA(1)=='\r'||input.LA(1)==' ' ) {
            	        input.consume();

            	    }
            	    else {
            	        MismatchedSetException mse = new MismatchedSetException(null,input);
            	        recover(mse);
            	        throw mse;}


            	    }
            	    break;

            	default :
            	    if ( cnt13 >= 1 ) break loop13;
                        EarlyExitException eee =
                            new EarlyExitException(13, input);
                        throw eee;
                }
                cnt13++;
            } while (true);


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "RULE_WS"

    // $ANTLR start "RULE_ANY_OTHER"
    public final void mRULE_ANY_OTHER() throws RecognitionException {
        try {
            int _type = RULE_ANY_OTHER;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalMyDsl.g:2070:16: ( . )
            // InternalMyDsl.g:2070:18: .
            {
            matchAny(); 

            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "RULE_ANY_OTHER"

    public void mTokens() throws RecognitionException {
        // InternalMyDsl.g:1:8: ( T__13 | T__14 | T__15 | T__16 | T__17 | T__18 | T__19 | T__20 | T__21 | T__22 | T__23 | T__24 | T__25 | T__26 | T__27 | T__28 | T__29 | T__30 | T__31 | T__32 | T__33 | T__34 | T__35 | T__36 | T__37 | T__38 | T__39 | T__40 | T__41 | T__42 | T__43 | T__44 | T__45 | T__46 | T__47 | T__48 | T__49 | T__50 | T__51 | T__52 | T__53 | T__54 | T__55 | T__56 | T__57 | RULE_IDENTIFIER | RULE_QUOTED_STRING | RULE_ID | RULE_INT | RULE_STRING | RULE_ML_COMMENT | RULE_SL_COMMENT | RULE_WS | RULE_ANY_OTHER )
        int alt14=54;
        alt14 = dfa14.predict(input);
        switch (alt14) {
            case 1 :
                // InternalMyDsl.g:1:10: T__13
                {
                mT__13(); 

                }
                break;
            case 2 :
                // InternalMyDsl.g:1:16: T__14
                {
                mT__14(); 

                }
                break;
            case 3 :
                // InternalMyDsl.g:1:22: T__15
                {
                mT__15(); 

                }
                break;
            case 4 :
                // InternalMyDsl.g:1:28: T__16
                {
                mT__16(); 

                }
                break;
            case 5 :
                // InternalMyDsl.g:1:34: T__17
                {
                mT__17(); 

                }
                break;
            case 6 :
                // InternalMyDsl.g:1:40: T__18
                {
                mT__18(); 

                }
                break;
            case 7 :
                // InternalMyDsl.g:1:46: T__19
                {
                mT__19(); 

                }
                break;
            case 8 :
                // InternalMyDsl.g:1:52: T__20
                {
                mT__20(); 

                }
                break;
            case 9 :
                // InternalMyDsl.g:1:58: T__21
                {
                mT__21(); 

                }
                break;
            case 10 :
                // InternalMyDsl.g:1:64: T__22
                {
                mT__22(); 

                }
                break;
            case 11 :
                // InternalMyDsl.g:1:70: T__23
                {
                mT__23(); 

                }
                break;
            case 12 :
                // InternalMyDsl.g:1:76: T__24
                {
                mT__24(); 

                }
                break;
            case 13 :
                // InternalMyDsl.g:1:82: T__25
                {
                mT__25(); 

                }
                break;
            case 14 :
                // InternalMyDsl.g:1:88: T__26
                {
                mT__26(); 

                }
                break;
            case 15 :
                // InternalMyDsl.g:1:94: T__27
                {
                mT__27(); 

                }
                break;
            case 16 :
                // InternalMyDsl.g:1:100: T__28
                {
                mT__28(); 

                }
                break;
            case 17 :
                // InternalMyDsl.g:1:106: T__29
                {
                mT__29(); 

                }
                break;
            case 18 :
                // InternalMyDsl.g:1:112: T__30
                {
                mT__30(); 

                }
                break;
            case 19 :
                // InternalMyDsl.g:1:118: T__31
                {
                mT__31(); 

                }
                break;
            case 20 :
                // InternalMyDsl.g:1:124: T__32
                {
                mT__32(); 

                }
                break;
            case 21 :
                // InternalMyDsl.g:1:130: T__33
                {
                mT__33(); 

                }
                break;
            case 22 :
                // InternalMyDsl.g:1:136: T__34
                {
                mT__34(); 

                }
                break;
            case 23 :
                // InternalMyDsl.g:1:142: T__35
                {
                mT__35(); 

                }
                break;
            case 24 :
                // InternalMyDsl.g:1:148: T__36
                {
                mT__36(); 

                }
                break;
            case 25 :
                // InternalMyDsl.g:1:154: T__37
                {
                mT__37(); 

                }
                break;
            case 26 :
                // InternalMyDsl.g:1:160: T__38
                {
                mT__38(); 

                }
                break;
            case 27 :
                // InternalMyDsl.g:1:166: T__39
                {
                mT__39(); 

                }
                break;
            case 28 :
                // InternalMyDsl.g:1:172: T__40
                {
                mT__40(); 

                }
                break;
            case 29 :
                // InternalMyDsl.g:1:178: T__41
                {
                mT__41(); 

                }
                break;
            case 30 :
                // InternalMyDsl.g:1:184: T__42
                {
                mT__42(); 

                }
                break;
            case 31 :
                // InternalMyDsl.g:1:190: T__43
                {
                mT__43(); 

                }
                break;
            case 32 :
                // InternalMyDsl.g:1:196: T__44
                {
                mT__44(); 

                }
                break;
            case 33 :
                // InternalMyDsl.g:1:202: T__45
                {
                mT__45(); 

                }
                break;
            case 34 :
                // InternalMyDsl.g:1:208: T__46
                {
                mT__46(); 

                }
                break;
            case 35 :
                // InternalMyDsl.g:1:214: T__47
                {
                mT__47(); 

                }
                break;
            case 36 :
                // InternalMyDsl.g:1:220: T__48
                {
                mT__48(); 

                }
                break;
            case 37 :
                // InternalMyDsl.g:1:226: T__49
                {
                mT__49(); 

                }
                break;
            case 38 :
                // InternalMyDsl.g:1:232: T__50
                {
                mT__50(); 

                }
                break;
            case 39 :
                // InternalMyDsl.g:1:238: T__51
                {
                mT__51(); 

                }
                break;
            case 40 :
                // InternalMyDsl.g:1:244: T__52
                {
                mT__52(); 

                }
                break;
            case 41 :
                // InternalMyDsl.g:1:250: T__53
                {
                mT__53(); 

                }
                break;
            case 42 :
                // InternalMyDsl.g:1:256: T__54
                {
                mT__54(); 

                }
                break;
            case 43 :
                // InternalMyDsl.g:1:262: T__55
                {
                mT__55(); 

                }
                break;
            case 44 :
                // InternalMyDsl.g:1:268: T__56
                {
                mT__56(); 

                }
                break;
            case 45 :
                // InternalMyDsl.g:1:274: T__57
                {
                mT__57(); 

                }
                break;
            case 46 :
                // InternalMyDsl.g:1:280: RULE_IDENTIFIER
                {
                mRULE_IDENTIFIER(); 

                }
                break;
            case 47 :
                // InternalMyDsl.g:1:296: RULE_QUOTED_STRING
                {
                mRULE_QUOTED_STRING(); 

                }
                break;
            case 48 :
                // InternalMyDsl.g:1:315: RULE_ID
                {
                mRULE_ID(); 

                }
                break;
            case 49 :
                // InternalMyDsl.g:1:323: RULE_INT
                {
                mRULE_INT(); 

                }
                break;
            case 50 :
                // InternalMyDsl.g:1:332: RULE_STRING
                {
                mRULE_STRING(); 

                }
                break;
            case 51 :
                // InternalMyDsl.g:1:344: RULE_ML_COMMENT
                {
                mRULE_ML_COMMENT(); 

                }
                break;
            case 52 :
                // InternalMyDsl.g:1:360: RULE_SL_COMMENT
                {
                mRULE_SL_COMMENT(); 

                }
                break;
            case 53 :
                // InternalMyDsl.g:1:376: RULE_WS
                {
                mRULE_WS(); 

                }
                break;
            case 54 :
                // InternalMyDsl.g:1:384: RULE_ANY_OTHER
                {
                mRULE_ANY_OTHER(); 

                }
                break;

        }

    }


    protected DFA14 dfa14 = new DFA14(this);
    static final String DFA14_eotS =
        "\3\uffff\1\47\1\42\3\47\1\uffff\22\47\2\42\2\uffff\2\42\4\uffff\2\47\2\uffff\7\47\1\uffff\4\47\1\141\25\47\11\uffff\4\47\1\177\10\47\1\uffff\27\47\2\uffff\4\47\1\uffff\4\47\1\u00a7\10\47\1\u00b0\23\47\1\u00c4\5\47\1\uffff\1\u00ca\7\47\1\uffff\10\47\1\u00da\12\47\1\uffff\5\47\1\uffff\1\u00ee\1\u00ef\1\47\1\u00f1\1\u00f2\1\47\1\u00f4\1\47\1\u00f6\6\47\1\uffff\14\47\1\u0109\1\u010a\1\u010b\4\47\2\uffff\1\47\2\uffff\1\47\1\uffff\1\47\1\uffff\1\47\1\u0114\13\47\1\u0120\4\47\3\uffff\1\47\1\u0126\3\47\1\u012a\2\47\1\uffff\5\47\1\u0132\5\47\1\uffff\1\47\1\u0139\3\47\1\uffff\1\u013d\2\47\1\uffff\1\u0140\1\47\1\u0142\3\47\1\u0146\1\uffff\2\47\1\u0149\3\47\1\uffff\2\47\1\u014f\1\uffff\2\47\1\uffff\1\47\1\uffff\1\47\1\u0154\1\47\1\uffff\2\47\1\uffff\1\u0158\1\47\1\u015a\1\u015b\1\u015c\1\uffff\1\u015d\3\47\1\uffff\3\47\1\uffff\1\u0164\4\uffff\1\u0165\1\u0166\1\47\1\u0168\2\47\3\uffff\1\47\1\uffff\3\47\1\u016f\1\47\1\u0171\1\uffff\1\47\1\uffff\5\47\1\u0178\1\uffff";
    static final String DFA14_eofS =
        "\u0179\uffff";
    static final String DFA14_minS =
        "\1\0\2\uffff\1\60\1\72\3\60\1\uffff\22\60\1\0\1\101\2\uffff\1\0\1\52\4\uffff\2\60\2\uffff\7\60\1\uffff\4\60\1\55\25\60\2\0\7\uffff\4\60\1\55\10\60\1\uffff\14\60\1\55\4\60\1\55\5\60\1\0\1\uffff\4\60\1\uffff\4\60\1\55\10\60\1\55\6\60\1\101\1\55\3\60\1\141\1\60\1\55\5\60\1\55\5\60\1\uffff\1\55\7\60\1\uffff\6\60\1\103\1\125\1\55\2\60\1\143\1\60\1\143\5\60\1\uffff\5\60\1\uffff\2\55\1\60\2\55\1\60\1\55\1\60\1\55\3\60\1\55\1\103\1\120\1\uffff\2\60\1\143\1\60\1\156\2\162\5\60\3\55\3\60\1\124\2\uffff\1\60\2\uffff\1\60\1\uffff\1\60\1\uffff\2\55\1\60\1\111\1\105\1\104\2\60\1\145\1\60\1\154\1\151\1\145\1\55\4\60\3\uffff\1\60\1\55\1\60\1\131\1\60\1\55\1\60\1\111\1\uffff\1\60\1\104\1\123\1\101\1\60\1\55\1\163\1\60\1\171\1\164\1\141\1\uffff\1\60\1\55\3\60\1\uffff\1\55\1\120\1\60\1\uffff\1\55\1\116\1\55\1\105\1\123\1\124\1\55\1\uffff\1\163\1\60\1\55\1\145\1\164\1\60\1\uffff\2\60\1\55\1\uffff\1\105\1\60\1\uffff\1\106\1\uffff\1\116\1\55\1\105\1\uffff\1\151\1\55\1\uffff\1\55\1\145\3\55\1\uffff\1\55\1\60\1\117\1\124\1\uffff\1\104\1\142\1\146\1\uffff\1\55\4\uffff\2\55\1\111\1\55\1\154\1\157\3\uffff\1\124\1\uffff\1\145\1\162\1\131\3\55\1\uffff\1\156\1\uffff\1\157\1\164\1\151\1\146\1\171\1\55\1\uffff";
    static final String DFA14_maxS =
        "\1\uffff\2\uffff\1\172\1\72\3\172\1\uffff\22\172\1\uffff\1\172\2\uffff\1\uffff\1\57\4\uffff\2\172\2\uffff\7\172\1\uffff\32\172\2\uffff\7\uffff\15\172\1\uffff\27\172\1\uffff\1\uffff\4\172\1\uffff\24\172\1\101\4\172\1\141\15\172\1\uffff\10\172\1\uffff\6\172\1\103\1\125\3\172\1\143\1\172\1\167\5\172\1\uffff\5\172\1\uffff\15\172\1\103\1\120\1\uffff\2\172\1\143\1\172\1\156\2\162\13\172\1\124\2\uffff\1\172\2\uffff\1\172\1\uffff\1\172\1\uffff\3\172\1\111\1\105\1\104\2\172\1\145\1\172\1\154\1\151\1\145\5\172\3\uffff\3\172\1\131\3\172\1\111\1\uffff\1\172\1\104\1\123\1\101\2\172\1\163\1\172\1\171\1\164\1\141\1\uffff\5\172\1\uffff\1\172\1\120\1\172\1\uffff\1\172\1\116\1\172\1\105\1\123\1\124\1\172\1\uffff\1\163\2\172\1\145\1\164\1\172\1\uffff\3\172\1\uffff\1\105\1\172\1\uffff\1\106\1\uffff\1\116\1\172\1\105\1\uffff\1\151\1\172\1\uffff\1\172\1\145\3\172\1\uffff\2\172\1\117\1\124\1\uffff\1\104\1\142\1\146\1\uffff\1\172\4\uffff\2\172\1\111\1\172\1\154\1\157\3\uffff\1\124\1\uffff\1\145\1\162\1\131\1\172\1\55\1\172\1\uffff\1\156\1\uffff\1\157\1\164\1\151\1\146\1\171\1\172\1\uffff";
    static final String DFA14_acceptS =
        "\1\uffff\1\1\1\2\5\uffff\1\10\24\uffff\1\60\1\61\2\uffff\1\65\1\66\1\1\1\2\2\uffff\1\56\1\4\7\uffff\1\10\34\uffff\1\57\1\60\1\61\1\62\1\63\1\64\1\65\15\uffff\1\27\30\uffff\1\57\4\uffff\1\6\47\uffff\1\11\10\uffff\1\20\23\uffff\1\5\5\uffff\1\13\17\uffff\1\40\23\uffff\1\15\1\25\1\uffff\1\14\1\42\1\uffff\1\37\1\uffff\1\30\22\uffff\1\17\1\7\1\12\10\uffff\1\23\13\uffff\1\53\5\uffff\1\44\3\uffff\1\26\7\uffff\1\45\6\uffff\1\55\3\uffff\1\21\2\uffff\1\22\1\uffff\1\24\3\uffff\1\43\2\uffff\1\50\5\uffff\1\16\4\uffff\1\41\3\uffff\1\51\1\uffff\1\54\1\3\1\35\1\36\6\uffff\1\52\1\33\1\34\1\uffff\1\32\6\uffff\1\46\1\uffff\1\31\6\uffff\1\47";
    static final String DFA14_specialS =
        "\1\1\32\uffff\1\2\3\uffff\1\0\53\uffff\1\3\1\5\54\uffff\1\4\u00ff\uffff}>";
    static final String[] DFA14_transitionS = {
            "\11\42\2\41\2\42\1\41\22\42\1\41\1\42\1\33\4\42\1\37\4\42\1\10\2\42\1\40\12\36\1\4\6\42\1\32\1\5\1\15\1\3\1\6\1\11\1\16\1\32\1\7\2\32\1\21\1\20\1\14\1\12\2\32\1\23\1\13\1\17\1\22\5\32\3\42\1\34\1\35\1\42\1\25\1\32\1\27\1\30\11\32\1\24\1\31\2\32\1\26\10\32\1\1\1\42\1\2\uff82\42",
            "",
            "",
            "\12\46\7\uffff\4\46\1\45\25\46\4\uffff\1\46\1\uffff\32\46",
            "\1\50",
            "\12\46\7\uffff\4\46\1\51\11\46\1\52\13\46\4\uffff\1\46\1\uffff\32\46",
            "\12\46\7\uffff\15\46\1\53\14\46\4\uffff\1\46\1\uffff\32\46",
            "\12\46\7\uffff\3\46\1\56\10\46\1\54\1\55\14\46\4\uffff\1\46\1\uffff\17\46\1\57\12\46",
            "",
            "\12\46\7\uffff\21\46\1\61\10\46\4\uffff\1\46\1\uffff\32\46",
            "\12\46\7\uffff\1\46\1\63\1\62\2\46\1\65\13\46\1\66\10\46\4\uffff\1\46\1\uffff\17\46\1\64\12\46",
            "\12\46\7\uffff\4\46\1\70\16\46\1\67\4\46\1\71\1\46\4\uffff\1\46\1\uffff\32\46",
            "\12\46\7\uffff\24\46\1\72\5\46\4\uffff\1\46\1\uffff\32\46",
            "\12\46\7\uffff\7\46\1\74\6\46\1\75\13\46\4\uffff\1\46\1\uffff\16\46\1\73\13\46",
            "\12\46\7\uffff\32\46\4\uffff\1\46\1\uffff\1\76\31\46",
            "\12\46\7\uffff\32\46\4\uffff\1\46\1\uffff\10\46\1\77\21\46",
            "\12\46\7\uffff\1\101\15\46\1\100\13\46\4\uffff\1\46\1\uffff\32\46",
            "\12\46\7\uffff\1\102\31\46\4\uffff\1\46\1\uffff\32\46",
            "\12\46\7\uffff\15\46\1\103\14\46\4\uffff\1\46\1\uffff\32\46",
            "\12\46\7\uffff\4\46\1\104\25\46\4\uffff\1\46\1\uffff\32\46",
            "\12\46\7\uffff\32\46\4\uffff\1\46\1\uffff\16\46\1\105\13\46",
            "\12\46\7\uffff\32\46\4\uffff\1\46\1\uffff\2\46\1\106\27\46",
            "\12\46\7\uffff\32\46\4\uffff\1\46\1\uffff\4\46\1\107\25\46",
            "\12\46\7\uffff\32\46\4\uffff\1\46\1\uffff\24\46\1\110\5\46",
            "\12\46\7\uffff\32\46\4\uffff\1\46\1\uffff\4\46\1\111\25\46",
            "\12\46\7\uffff\32\46\4\uffff\1\46\1\uffff\1\46\1\112\30\46",
            "\12\46\7\uffff\32\46\4\uffff\1\46\1\uffff\32\46",
            "\42\114\1\115\71\114\1\113\uffa3\114",
            "\32\116\4\uffff\1\116\1\uffff\32\116",
            "",
            "",
            "\0\120",
            "\1\121\4\uffff\1\122",
            "",
            "",
            "",
            "",
            "\12\46\7\uffff\5\46\1\124\14\46\1\125\7\46\4\uffff\1\46\1\uffff\32\46",
            "\12\46\7\uffff\32\46\4\uffff\1\46\1\uffff\32\46",
            "",
            "",
            "\12\46\7\uffff\6\46\1\126\23\46\4\uffff\1\46\1\uffff\32\46",
            "\12\46\7\uffff\16\46\1\127\13\46\4\uffff\1\46\1\uffff\32\46",
            "\12\46\7\uffff\3\46\1\130\26\46\4\uffff\1\46\1\uffff\32\46",
            "\12\46\7\uffff\17\46\1\131\12\46\4\uffff\1\46\1\uffff\32\46",
            "\12\46\7\uffff\23\46\1\132\6\46\4\uffff\1\46\1\uffff\32\46",
            "\12\46\7\uffff\4\46\1\133\25\46\4\uffff\1\46\1\uffff\32\46",
            "\12\46\7\uffff\1\134\31\46\4\uffff\1\46\1\uffff\32\46",
            "",
            "\12\46\7\uffff\16\46\1\135\13\46\4\uffff\1\46\1\uffff\32\46",
            "\12\46\7\uffff\23\46\1\136\6\46\4\uffff\1\46\1\uffff\32\46",
            "\12\46\7\uffff\11\46\1\137\20\46\4\uffff\1\46\1\uffff\32\46",
            "\12\46\7\uffff\32\46\4\uffff\1\46\1\uffff\1\140\31\46",
            "\1\47\2\uffff\12\46\7\uffff\32\46\4\uffff\1\46\1\uffff\32\46",
            "\12\46\7\uffff\6\46\1\142\23\46\4\uffff\1\46\1\uffff\32\46",
            "\12\46\7\uffff\1\144\20\46\1\143\10\46\4\uffff\1\46\1\uffff\32\46",
            "\12\46\7\uffff\20\46\1\145\11\46\4\uffff\1\46\1\uffff\32\46",
            "\12\46\7\uffff\15\46\1\146\14\46\4\uffff\1\46\1\uffff\32\46",
            "\12\46\7\uffff\13\46\1\147\16\46\4\uffff\1\46\1\uffff\32\46",
            "\12\46\7\uffff\32\46\4\uffff\1\46\1\uffff\24\46\1\150\5\46",
            "\12\46\7\uffff\16\46\1\151\13\46\4\uffff\1\46\1\uffff\32\46",
            "\12\46\7\uffff\15\46\1\152\14\46\4\uffff\1\46\1\uffff\32\46",
            "\12\46\7\uffff\32\46\4\uffff\1\46\1\uffff\24\46\1\153\5\46",
            "\12\46\7\uffff\32\46\4\uffff\1\46\1\uffff\14\46\1\154\15\46",
            "\12\46\7\uffff\3\46\1\155\26\46\4\uffff\1\46\1\uffff\32\46",
            "\12\46\7\uffff\27\46\1\156\2\46\4\uffff\1\46\1\uffff\32\46",
            "\12\46\7\uffff\22\46\1\157\7\46\4\uffff\1\46\1\uffff\32\46",
            "\12\46\7\uffff\10\46\1\160\21\46\4\uffff\1\46\1\uffff\32\46",
            "\12\46\7\uffff\5\46\1\161\17\46\1\162\4\46\4\uffff\1\46\1\uffff\32\46",
            "\12\46\7\uffff\32\46\4\uffff\1\46\1\uffff\23\46\1\163\6\46",
            "\12\46\7\uffff\32\46\4\uffff\1\46\1\uffff\2\46\1\164\27\46",
            "\12\46\7\uffff\32\46\4\uffff\1\46\1\uffff\1\165\31\46",
            "\12\46\7\uffff\32\46\4\uffff\1\46\1\uffff\21\46\1\166\10\46",
            "\12\46\7\uffff\32\46\4\uffff\1\46\1\uffff\17\46\1\167\12\46",
            "\12\46\7\uffff\32\46\4\uffff\1\46\1\uffff\22\46\1\170\7\46",
            "\42\120\1\171\71\120\1\171\uffa3\120",
            "\42\114\1\115\71\114\1\113\uffa3\114",
            "",
            "",
            "",
            "",
            "",
            "",
            "",
            "\12\46\7\uffff\10\46\1\173\21\46\4\uffff\1\46\1\uffff\32\46",
            "\12\46\7\uffff\2\46\1\174\27\46\4\uffff\1\46\1\uffff\32\46",
            "\12\46\7\uffff\10\46\1\175\21\46\4\uffff\1\46\1\uffff\32\46",
            "\12\46\7\uffff\13\46\1\176\16\46\4\uffff\1\46\1\uffff\32\46",
            "\1\47\2\uffff\12\46\7\uffff\32\46\4\uffff\1\46\1\uffff\32\46",
            "\12\46\7\uffff\16\46\1\u0080\13\46\4\uffff\1\46\1\uffff\32\46",
            "\12\46\7\uffff\4\46\1\u0081\25\46\4\uffff\1\46\1\uffff\32\46",
            "\12\46\7\uffff\15\46\1\u0082\14\46\4\uffff\1\46\1\uffff\32\46",
            "\12\46\7\uffff\32\46\4\uffff\1\46\1\uffff\3\46\1\u0083\26\46",
            "\12\46\7\uffff\14\46\1\u0084\15\46\4\uffff\1\46\1\uffff\32\46",
            "\12\46\7\uffff\4\46\1\u0085\25\46\4\uffff\1\46\1\uffff\32\46",
            "\12\46\7\uffff\4\46\1\u0086\25\46\4\uffff\1\46\1\uffff\32\46",
            "\12\46\7\uffff\32\46\4\uffff\1\46\1\uffff\20\46\1\u0087\11\46",
            "",
            "\12\46\7\uffff\1\u0088\31\46\4\uffff\1\46\1\uffff\32\46",
            "\12\46\7\uffff\10\46\1\u0089\21\46\4\uffff\1\46\1\uffff\32\46",
            "\12\46\7\uffff\23\46\1\u008a\6\46\4\uffff\1\46\1\uffff\32\46",
            "\12\46\7\uffff\24\46\1\u008b\5\46\4\uffff\1\46\1\uffff\32\46",
            "\12\46\7\uffff\23\46\1\u008c\6\46\4\uffff\1\46\1\uffff\32\46",
            "\12\46\7\uffff\13\46\1\u008d\16\46\4\uffff\1\46\1\uffff\32\46",
            "\12\46\7\uffff\32\46\4\uffff\1\46\1\uffff\15\46\1\u008e\14\46",
            "\12\46\7\uffff\10\46\1\u008f\21\46\4\uffff\1\46\1\uffff\32\46",
            "\12\46\7\uffff\23\46\1\u0090\6\46\4\uffff\1\46\1\uffff\32\46",
            "\12\46\7\uffff\32\46\4\uffff\1\46\1\uffff\6\46\1\u0091\23\46",
            "\12\46\7\uffff\32\46\4\uffff\1\46\1\uffff\4\46\1\u0092\25\46",
            "\12\46\7\uffff\24\46\1\u0093\5\46\4\uffff\1\46\1\uffff\32\46",
            "\1\u0094\2\uffff\12\46\7\uffff\32\46\4\uffff\1\46\1\uffff\32\46",
            "\12\46\7\uffff\23\46\1\u0095\6\46\4\uffff\1\46\1\uffff\32\46",
            "\12\46\7\uffff\23\46\1\u0096\6\46\4\uffff\1\46\1\uffff\32\46",
            "\12\46\7\uffff\4\46\1\u0097\25\46\4\uffff\1\46\1\uffff\32\46",
            "\12\46\7\uffff\10\46\1\u0098\21\46\4\uffff\1\46\1\uffff\32\46",
            "\1\u0099\2\uffff\12\46\7\uffff\32\46\4\uffff\1\46\1\uffff\32\46",
            "\12\46\7\uffff\32\46\4\uffff\1\46\1\uffff\4\46\1\u009a\25\46",
            "\12\46\7\uffff\32\46\4\uffff\1\46\1\uffff\3\46\1\u009b\26\46",
            "\12\46\7\uffff\32\46\4\uffff\1\46\1\uffff\21\46\1\u009c\10\46",
            "\12\46\7\uffff\32\46\4\uffff\1\46\1\uffff\21\46\1\u009d\10\46",
            "\12\46\7\uffff\32\46\4\uffff\1\46\1\uffff\16\46\1\u009e\13\46",
            "\42\114\1\115\71\114\1\113\uffa3\114",
            "",
            "\12\46\7\uffff\15\46\1\u009f\14\46\4\uffff\1\46\1\uffff\32\46",
            "\12\46\7\uffff\21\46\1\u00a0\10\46\4\uffff\1\46\1\uffff\32\46",
            "\12\46\7\uffff\15\46\1\u00a1\14\46\4\uffff\1\46\1\uffff\32\46",
            "\12\46\7\uffff\4\46\1\u00a2\25\46\4\uffff\1\46\1\uffff\32\46",
            "",
            "\12\46\7\uffff\21\46\1\u00a3\10\46\4\uffff\1\46\1\uffff\32\46",
            "\12\46\7\uffff\6\46\1\u00a4\23\46\4\uffff\1\46\1\uffff\32\46",
            "\12\46\7\uffff\23\46\1\u00a5\6\46\4\uffff\1\46\1\uffff\32\46",
            "\12\46\7\uffff\32\46\4\uffff\1\46\1\uffff\3\46\1\u00a6\26\46",
            "\1\47\2\uffff\12\46\7\uffff\32\46\4\uffff\1\46\1\uffff\32\46",
            "\12\46\7\uffff\23\46\1\u00a8\6\46\4\uffff\1\46\1\uffff\32\46",
            "\12\46\7\uffff\2\46\1\u00a9\27\46\4\uffff\1\46\1\uffff\32\46",
            "\12\46\7\uffff\32\46\4\uffff\1\46\1\uffff\24\46\1\u00aa\5\46",
            "\12\46\7\uffff\15\46\1\u00ab\14\46\4\uffff\1\46\1\uffff\32\46",
            "\12\46\7\uffff\15\46\1\u00ac\14\46\4\uffff\1\46\1\uffff\32\46",
            "\12\46\7\uffff\24\46\1\u00ad\5\46\4\uffff\1\46\1\uffff\32\46",
            "\12\46\7\uffff\4\46\1\u00ae\25\46\4\uffff\1\46\1\uffff\32\46",
            "\12\46\7\uffff\1\u00af\31\46\4\uffff\1\46\1\uffff\32\46",
            "\1\47\2\uffff\12\46\7\uffff\32\46\4\uffff\1\46\1\uffff\32\46",
            "\12\46\7\uffff\32\46\4\uffff\1\46\1\uffff\23\46\1\u00b1\6\46",
            "\12\46\7\uffff\2\46\1\u00b2\27\46\4\uffff\1\46\1\uffff\32\46",
            "\12\46\7\uffff\1\u00b3\31\46\4\uffff\1\46\1\uffff\32\46",
            "\12\46\7\uffff\32\46\4\uffff\1\46\1\uffff\4\46\1\u00b4\25\46",
            "\12\46\7\uffff\23\46\1\u00b5\6\46\4\uffff\1\46\1\uffff\32\46",
            "\12\46\7\uffff\13\46\1\u00b6\16\46\4\uffff\1\46\1\uffff\32\46",
            "\1\u00b7",
            "\1\u00b8\2\uffff\12\46\7\uffff\32\46\4\uffff\1\46\1\uffff\32\46",
            "\12\46\7\uffff\22\46\1\u00b9\7\46\4\uffff\1\46\1\uffff\32\46",
            "\12\46\7\uffff\21\46\1\u00ba\10\46\4\uffff\1\46\1\uffff\32\46",
            "\12\46\7\uffff\22\46\1\u00bb\7\46\4\uffff\1\46\1\uffff\32\46",
            "\1\u00bc",
            "\12\46\7\uffff\32\46\4\uffff\1\46\1\uffff\22\46\1\u00bd\7\46",
            "\1\u00be\2\uffff\12\46\7\uffff\32\46\4\uffff\1\46\1\uffff\32\46",
            "\12\46\7\uffff\32\46\4\uffff\1\46\1\uffff\4\46\1\u00bf\25\46",
            "\12\46\7\uffff\32\46\4\uffff\1\46\1\uffff\4\46\1\u00c0\25\46",
            "\12\46\7\uffff\32\46\4\uffff\1\46\1\uffff\13\46\1\u00c1\16\46",
            "\12\46\7\uffff\10\46\1\u00c2\21\46\4\uffff\1\46\1\uffff\32\46",
            "\12\46\7\uffff\10\46\1\u00c3\21\46\4\uffff\1\46\1\uffff\32\46",
            "\1\47\2\uffff\12\46\7\uffff\32\46\4\uffff\1\46\1\uffff\32\46",
            "\12\46\7\uffff\1\u00c5\31\46\4\uffff\1\46\1\uffff\32\46",
            "\12\46\7\uffff\23\46\1\u00c6\6\46\4\uffff\1\46\1\uffff\32\46",
            "\12\46\7\uffff\4\46\1\u00c7\25\46\4\uffff\1\46\1\uffff\32\46",
            "\12\46\7\uffff\10\46\1\u00c8\21\46\4\uffff\1\46\1\uffff\32\46",
            "\12\46\7\uffff\32\46\4\uffff\1\46\1\uffff\21\46\1\u00c9\10\46",
            "",
            "\1\47\2\uffff\12\46\7\uffff\32\46\4\uffff\1\46\1\uffff\32\46",
            "\12\46\7\uffff\23\46\1\u00cb\6\46\4\uffff\1\46\1\uffff\32\46",
            "\12\46\7\uffff\32\46\4\uffff\1\46\1\uffff\4\46\1\u00cc\25\46",
            "\12\46\7\uffff\10\46\1\u00cd\21\46\4\uffff\1\46\1\uffff\32\46",
            "\12\46\7\uffff\6\46\1\u00ce\23\46\4\uffff\1\46\1\uffff\32\46",
            "\12\46\7\uffff\22\46\1\u00cf\7\46\4\uffff\1\46\1\uffff\32\46",
            "\12\46\7\uffff\15\46\1\u00d0\14\46\4\uffff\1\46\1\uffff\32\46",
            "\12\46\7\uffff\27\46\1\u00d1\2\46\4\uffff\1\46\1\uffff\32\46",
            "",
            "\12\46\7\uffff\32\46\4\uffff\1\46\1\uffff\4\46\1\u00d2\25\46",
            "\12\46\7\uffff\4\46\1\u00d3\25\46\4\uffff\1\46\1\uffff\32\46",
            "\12\46\7\uffff\2\46\1\u00d4\27\46\4\uffff\1\46\1\uffff\32\46",
            "\3\46\1\u00d5\6\46\7\uffff\32\46\4\uffff\1\46\1\uffff\32\46",
            "\12\46\7\uffff\32\46\4\uffff\1\46\1\uffff\10\46\1\u00d6\21\46",
            "\12\46\7\uffff\4\46\1\u00d7\25\46\4\uffff\1\46\1\uffff\32\46",
            "\1\u00d8",
            "\1\u00d9",
            "\1\47\2\uffff\12\46\7\uffff\32\46\4\uffff\1\46\1\uffff\32\46",
            "\12\46\7\uffff\4\46\1\u00db\25\46\4\uffff\1\46\1\uffff\32\46",
            "\12\46\7\uffff\10\46\1\u00dc\21\46\4\uffff\1\46\1\uffff\32\46",
            "\1\u00dd",
            "\12\46\7\uffff\32\46\4\uffff\1\46\1\uffff\22\46\1\u00de\7\46",
            "\1\u00e1\13\uffff\1\u00df\7\uffff\1\u00e0",
            "\12\46\7\uffff\32\46\4\uffff\1\46\1\uffff\15\46\1\u00e2\14\46",
            "\12\46\7\uffff\32\46\4\uffff\1\46\1\uffff\2\46\1\u00e3\27\46",
            "\12\46\7\uffff\32\46\4\uffff\1\46\1\uffff\4\46\1\u00e4\25\46",
            "\12\46\7\uffff\23\46\1\u00e5\6\46\4\uffff\1\46\1\uffff\32\46",
            "\12\46\7\uffff\17\46\1\u00e6\12\46\4\uffff\1\46\1\uffff\32\46",
            "",
            "\12\46\7\uffff\15\46\1\u00e7\14\46\4\uffff\1\46\1\uffff\32\46",
            "\12\46\7\uffff\22\46\1\u00e8\7\46\4\uffff\1\46\1\uffff\32\46",
            "\12\46\7\uffff\21\46\1\u00e9\10\46\4\uffff\1\46\1\uffff\32\46",
            "\12\46\7\uffff\5\46\1\u00ea\15\46\1\u00eb\6\46\4\uffff\1\46\1\uffff\32\46",
            "\12\46\7\uffff\32\46\4\uffff\1\46\1\uffff\4\46\1\u00ec\25\46",
            "",
            "\1\u00ed\2\uffff\12\46\7\uffff\32\46\4\uffff\1\46\1\uffff\32\46",
            "\1\47\2\uffff\12\46\7\uffff\32\46\4\uffff\1\46\1\uffff\32\46",
            "\12\46\7\uffff\31\46\1\u00f0\4\uffff\1\46\1\uffff\32\46",
            "\1\47\2\uffff\12\46\7\uffff\32\46\4\uffff\1\46\1\uffff\32\46",
            "\1\47\2\uffff\12\46\7\uffff\32\46\4\uffff\1\46\1\uffff\32\46",
            "\12\46\7\uffff\2\46\1\u00f3\27\46\4\uffff\1\46\1\uffff\32\46",
            "\1\47\2\uffff\12\46\7\uffff\32\46\4\uffff\1\46\1\uffff\32\46",
            "\12\46\7\uffff\32\46\4\uffff\1\46\1\uffff\21\46\1\u00f5\10\46",
            "\1\47\2\uffff\12\46\7\uffff\32\46\4\uffff\1\46\1\uffff\32\46",
            "\12\46\7\uffff\23\46\1\u00f7\6\46\4\uffff\1\46\1\uffff\32\46",
            "\2\46\1\u00f8\7\46\7\uffff\32\46\4\uffff\1\46\1\uffff\32\46",
            "\12\46\7\uffff\32\46\4\uffff\1\46\1\uffff\2\46\1\u00f9\27\46",
            "\1\u00fa\2\uffff\12\46\7\uffff\32\46\4\uffff\1\46\1\uffff\32\46",
            "\1\u00fb",
            "\1\u00fc",
            "",
            "\12\46\7\uffff\15\46\1\u00fd\14\46\4\uffff\1\46\1\uffff\32\46",
            "\12\46\7\uffff\16\46\1\u00fe\13\46\4\uffff\1\46\1\uffff\32\46",
            "\1\u00ff",
            "\12\46\7\uffff\32\46\4\uffff\1\46\1\uffff\10\46\1\u0100\21\46",
            "\1\u0101",
            "\1\u0102",
            "\1\u0103",
            "\12\46\7\uffff\32\46\4\uffff\1\46\1\uffff\23\46\1\u0104\6\46",
            "\12\46\7\uffff\32\46\4\uffff\1\46\1\uffff\1\u0105\31\46",
            "\12\46\7\uffff\32\46\4\uffff\1\46\1\uffff\23\46\1\u0106\6\46",
            "\12\46\7\uffff\10\46\1\u0107\21\46\4\uffff\1\46\1\uffff\32\46",
            "\12\46\7\uffff\23\46\1\u0108\6\46\4\uffff\1\46\1\uffff\32\46",
            "\1\47\2\uffff\12\46\7\uffff\32\46\4\uffff\1\46\1\uffff\32\46",
            "\1\47\2\uffff\12\46\7\uffff\32\46\4\uffff\1\46\1\uffff\32\46",
            "\1\47\2\uffff\12\46\7\uffff\32\46\4\uffff\1\46\1\uffff\32\46",
            "\12\46\7\uffff\10\46\1\u010c\21\46\4\uffff\1\46\1\uffff\32\46",
            "\12\46\7\uffff\30\46\1\u010d\1\46\4\uffff\1\46\1\uffff\32\46",
            "\12\46\7\uffff\32\46\4\uffff\1\46\1\uffff\22\46\1\u010e\7\46",
            "\1\u010f",
            "",
            "",
            "\12\46\7\uffff\1\u0110\31\46\4\uffff\1\46\1\uffff\32\46",
            "",
            "",
            "\12\46\7\uffff\4\46\1\u0111\25\46\4\uffff\1\46\1\uffff\32\46",
            "",
            "\3\46\1\u0112\6\46\7\uffff\32\46\4\uffff\1\46\1\uffff\32\46",
            "",
            "\1\u0113\2\uffff\12\46\7\uffff\32\46\4\uffff\1\46\1\uffff\32\46",
            "\1\47\2\uffff\12\46\7\uffff\32\46\4\uffff\1\46\1\uffff\32\46",
            "\12\46\7\uffff\32\46\4\uffff\1\46\1\uffff\12\46\1\u0115\17\46",
            "\1\u0116",
            "\1\u0117",
            "\1\u0118",
            "\12\46\7\uffff\2\46\1\u0119\27\46\4\uffff\1\46\1\uffff\32\46",
            "\12\46\7\uffff\15\46\1\u011a\14\46\4\uffff\1\46\1\uffff\32\46",
            "\1\u011b",
            "\12\46\7\uffff\32\46\4\uffff\1\46\1\uffff\1\46\1\u011c\30\46",
            "\1\u011d",
            "\1\u011e",
            "\1\u011f",
            "\1\47\2\uffff\12\46\7\uffff\32\46\4\uffff\1\46\1\uffff\32\46",
            "\12\46\7\uffff\32\46\4\uffff\1\46\1\uffff\23\46\1\u0121\6\46",
            "\12\46\7\uffff\32\46\4\uffff\1\46\1\uffff\4\46\1\u0122\25\46",
            "\12\46\7\uffff\16\46\1\u0123\13\46\4\uffff\1\46\1\uffff\32\46",
            "\12\46\7\uffff\10\46\1\u0124\21\46\4\uffff\1\46\1\uffff\32\46",
            "",
            "",
            "",
            "\12\46\7\uffff\4\46\1\u0125\25\46\4\uffff\1\46\1\uffff\32\46",
            "\1\47\2\uffff\12\46\7\uffff\32\46\4\uffff\1\46\1\uffff\32\46",
            "\12\46\7\uffff\32\46\4\uffff\1\46\1\uffff\22\46\1\u0127\7\46",
            "\1\u0128",
            "\12\46\7\uffff\23\46\1\u0129\6\46\4\uffff\1\46\1\uffff\32\46",
            "\1\47\2\uffff\12\46\7\uffff\32\46\4\uffff\1\46\1\uffff\32\46",
            "\2\46\1\u012b\7\46\7\uffff\32\46\4\uffff\1\46\1\uffff\32\46",
            "\1\u012c",
            "",
            "\12\46\7\uffff\32\46\4\uffff\1\46\1\uffff\22\46\1\u012d\7\46",
            "\1\u012e",
            "\1\u012f",
            "\1\u0130",
            "\12\46\7\uffff\4\46\1\u0131\25\46\4\uffff\1\46\1\uffff\32\46",
            "\1\47\2\uffff\12\46\7\uffff\32\46\4\uffff\1\46\1\uffff\32\46",
            "\1\u0133",
            "\12\46\7\uffff\32\46\4\uffff\1\46\1\uffff\13\46\1\u0134\16\46",
            "\1\u0135",
            "\1\u0136",
            "\1\u0137",
            "",
            "\12\46\7\uffff\32\46\4\uffff\1\46\1\uffff\4\46\1\u0138\25\46",
            "\1\47\2\uffff\12\46\7\uffff\32\46\4\uffff\1\46\1\uffff\32\46",
            "\12\46\7\uffff\15\46\1\u013a\14\46\4\uffff\1\46\1\uffff\32\46",
            "\12\46\7\uffff\16\46\1\u013b\13\46\4\uffff\1\46\1\uffff\32\46",
            "\12\46\7\uffff\21\46\1\u013c\10\46\4\uffff\1\46\1\uffff\32\46",
            "",
            "\1\47\2\uffff\12\46\7\uffff\32\46\4\uffff\1\46\1\uffff\32\46",
            "\1\u013e",
            "\12\46\7\uffff\10\46\1\u013f\21\46\4\uffff\1\46\1\uffff\32\46",
            "",
            "\1\47\2\uffff\12\46\7\uffff\32\46\4\uffff\1\46\1\uffff\32\46",
            "\1\u0141",
            "\1\47\2\uffff\12\46\7\uffff\32\46\4\uffff\1\46\1\uffff\32\46",
            "\1\u0143",
            "\1\u0144",
            "\1\u0145",
            "\1\47\2\uffff\12\46\7\uffff\32\46\4\uffff\1\46\1\uffff\32\46",
            "",
            "\1\u0147",
            "\12\46\7\uffff\32\46\4\uffff\1\46\1\uffff\4\46\1\u0148\25\46",
            "\1\47\2\uffff\12\47\7\uffff\32\47\4\uffff\1\47\1\uffff\32\47",
            "\1\u014a",
            "\1\u014b",
            "\12\46\7\uffff\32\46\4\uffff\1\46\1\uffff\3\46\1\u014c\26\46",
            "",
            "\12\46\7\uffff\22\46\1\u014d\7\46\4\uffff\1\46\1\uffff\32\46",
            "\12\46\7\uffff\15\46\1\u014e\14\46\4\uffff\1\46\1\uffff\32\46",
            "\1\47\2\uffff\12\46\7\uffff\32\46\4\uffff\1\46\1\uffff\32\46",
            "",
            "\1\u0150",
            "\12\46\7\uffff\16\46\1\u0151\13\46\4\uffff\1\46\1\uffff\32\46",
            "",
            "\1\u0152",
            "",
            "\1\u0153",
            "\1\47\2\uffff\12\47\7\uffff\32\47\4\uffff\1\47\1\uffff\32\47",
            "\1\u0155",
            "",
            "\1\u0156",
            "\1\u0157\2\uffff\12\46\7\uffff\32\46\4\uffff\1\46\1\uffff\32\46",
            "",
            "\1\47\2\uffff\12\47\7\uffff\32\47\4\uffff\1\47\1\uffff\32\47",
            "\1\u0159",
            "\1\47\2\uffff\12\46\7\uffff\32\46\4\uffff\1\46\1\uffff\32\46",
            "\1\47\2\uffff\12\46\7\uffff\32\46\4\uffff\1\46\1\uffff\32\46",
            "\1\47\2\uffff\12\46\7\uffff\32\46\4\uffff\1\46\1\uffff\32\46",
            "",
            "\1\47\2\uffff\12\47\7\uffff\32\47\4\uffff\1\47\1\uffff\32\47",
            "\12\46\7\uffff\15\46\1\u015e\14\46\4\uffff\1\46\1\uffff\32\46",
            "\1\u015f",
            "\1\u0160",
            "",
            "\1\u0161",
            "\1\u0162",
            "\1\u0163",
            "",
            "\1\47\2\uffff\12\47\7\uffff\32\47\4\uffff\1\47\1\uffff\32\47",
            "",
            "",
            "",
            "",
            "\1\47\2\uffff\12\46\7\uffff\32\46\4\uffff\1\46\1\uffff\32\46",
            "\1\47\2\uffff\12\47\7\uffff\32\47\4\uffff\1\47\1\uffff\32\47",
            "\1\u0167",
            "\1\47\2\uffff\12\47\7\uffff\32\47\4\uffff\1\47\1\uffff\32\47",
            "\1\u0169",
            "\1\u016a",
            "",
            "",
            "",
            "\1\u016b",
            "",
            "\1\u016c",
            "\1\u016d",
            "\1\u016e",
            "\1\47\2\uffff\12\47\7\uffff\32\47\4\uffff\1\47\1\uffff\32\47",
            "\1\u0170",
            "\1\47\2\uffff\12\47\7\uffff\32\47\4\uffff\1\47\1\uffff\32\47",
            "",
            "\1\u0172",
            "",
            "\1\u0173",
            "\1\u0174",
            "\1\u0175",
            "\1\u0176",
            "\1\u0177",
            "\1\47\2\uffff\12\47\7\uffff\32\47\4\uffff\1\47\1\uffff\32\47",
            ""
    };

    static final short[] DFA14_eot = DFA.unpackEncodedString(DFA14_eotS);
    static final short[] DFA14_eof = DFA.unpackEncodedString(DFA14_eofS);
    static final char[] DFA14_min = DFA.unpackEncodedStringToUnsignedChars(DFA14_minS);
    static final char[] DFA14_max = DFA.unpackEncodedStringToUnsignedChars(DFA14_maxS);
    static final short[] DFA14_accept = DFA.unpackEncodedString(DFA14_acceptS);
    static final short[] DFA14_special = DFA.unpackEncodedString(DFA14_specialS);
    static final short[][] DFA14_transition;

    static {
        int numStates = DFA14_transitionS.length;
        DFA14_transition = new short[numStates][];
        for (int i=0; i<numStates; i++) {
            DFA14_transition[i] = DFA.unpackEncodedString(DFA14_transitionS[i]);
        }
    }

    class DFA14 extends DFA {

        public DFA14(BaseRecognizer recognizer) {
            this.recognizer = recognizer;
            this.decisionNumber = 14;
            this.eot = DFA14_eot;
            this.eof = DFA14_eof;
            this.min = DFA14_min;
            this.max = DFA14_max;
            this.accept = DFA14_accept;
            this.special = DFA14_special;
            this.transition = DFA14_transition;
        }
        public String getDescription() {
            return "1:1: Tokens : ( T__13 | T__14 | T__15 | T__16 | T__17 | T__18 | T__19 | T__20 | T__21 | T__22 | T__23 | T__24 | T__25 | T__26 | T__27 | T__28 | T__29 | T__30 | T__31 | T__32 | T__33 | T__34 | T__35 | T__36 | T__37 | T__38 | T__39 | T__40 | T__41 | T__42 | T__43 | T__44 | T__45 | T__46 | T__47 | T__48 | T__49 | T__50 | T__51 | T__52 | T__53 | T__54 | T__55 | T__56 | T__57 | RULE_IDENTIFIER | RULE_QUOTED_STRING | RULE_ID | RULE_INT | RULE_STRING | RULE_ML_COMMENT | RULE_SL_COMMENT | RULE_WS | RULE_ANY_OTHER );";
        }
        public int specialStateTransition(int s, IntStream _input) throws NoViableAltException {
            IntStream input = _input;
        	int _s = s;
            switch ( s ) {
                    case 0 : 
                        int LA14_31 = input.LA(1);

                        s = -1;
                        if ( ((LA14_31>='\u0000' && LA14_31<='\uFFFF')) ) {s = 80;}

                        else s = 34;

                        if ( s>=0 ) return s;
                        break;
                    case 1 : 
                        int LA14_0 = input.LA(1);

                        s = -1;
                        if ( (LA14_0=='{') ) {s = 1;}

                        else if ( (LA14_0=='}') ) {s = 2;}

                        else if ( (LA14_0=='D') ) {s = 3;}

                        else if ( (LA14_0==':') ) {s = 4;}

                        else if ( (LA14_0=='B') ) {s = 5;}

                        else if ( (LA14_0=='E') ) {s = 6;}

                        else if ( (LA14_0=='I') ) {s = 7;}

                        else if ( (LA14_0==',') ) {s = 8;}

                        else if ( (LA14_0=='F') ) {s = 9;}

                        else if ( (LA14_0=='O') ) {s = 10;}

                        else if ( (LA14_0=='S') ) {s = 11;}

                        else if ( (LA14_0=='N') ) {s = 12;}

                        else if ( (LA14_0=='C') ) {s = 13;}

                        else if ( (LA14_0=='G') ) {s = 14;}

                        else if ( (LA14_0=='T') ) {s = 15;}

                        else if ( (LA14_0=='M') ) {s = 16;}

                        else if ( (LA14_0=='L') ) {s = 17;}

                        else if ( (LA14_0=='U') ) {s = 18;}

                        else if ( (LA14_0=='R') ) {s = 19;}

                        else if ( (LA14_0=='n') ) {s = 20;}

                        else if ( (LA14_0=='a') ) {s = 21;}

                        else if ( (LA14_0=='r') ) {s = 22;}

                        else if ( (LA14_0=='c') ) {s = 23;}

                        else if ( (LA14_0=='d') ) {s = 24;}

                        else if ( (LA14_0=='o') ) {s = 25;}

                        else if ( (LA14_0=='A'||LA14_0=='H'||(LA14_0>='J' && LA14_0<='K')||(LA14_0>='P' && LA14_0<='Q')||(LA14_0>='V' && LA14_0<='Z')||LA14_0=='b'||(LA14_0>='e' && LA14_0<='m')||(LA14_0>='p' && LA14_0<='q')||(LA14_0>='s' && LA14_0<='z')) ) {s = 26;}

                        else if ( (LA14_0=='\"') ) {s = 27;}

                        else if ( (LA14_0=='^') ) {s = 28;}

                        else if ( (LA14_0=='_') ) {s = 29;}

                        else if ( ((LA14_0>='0' && LA14_0<='9')) ) {s = 30;}

                        else if ( (LA14_0=='\'') ) {s = 31;}

                        else if ( (LA14_0=='/') ) {s = 32;}

                        else if ( ((LA14_0>='\t' && LA14_0<='\n')||LA14_0=='\r'||LA14_0==' ') ) {s = 33;}

                        else if ( ((LA14_0>='\u0000' && LA14_0<='\b')||(LA14_0>='\u000B' && LA14_0<='\f')||(LA14_0>='\u000E' && LA14_0<='\u001F')||LA14_0=='!'||(LA14_0>='#' && LA14_0<='&')||(LA14_0>='(' && LA14_0<='+')||(LA14_0>='-' && LA14_0<='.')||(LA14_0>=';' && LA14_0<='@')||(LA14_0>='[' && LA14_0<=']')||LA14_0=='`'||LA14_0=='|'||(LA14_0>='~' && LA14_0<='\uFFFF')) ) {s = 34;}

                        if ( s>=0 ) return s;
                        break;
                    case 2 : 
                        int LA14_27 = input.LA(1);

                        s = -1;
                        if ( (LA14_27=='\\') ) {s = 75;}

                        else if ( ((LA14_27>='\u0000' && LA14_27<='!')||(LA14_27>='#' && LA14_27<='[')||(LA14_27>=']' && LA14_27<='\uFFFF')) ) {s = 76;}

                        else if ( (LA14_27=='\"') ) {s = 77;}

                        else s = 34;

                        if ( s>=0 ) return s;
                        break;
                    case 3 : 
                        int LA14_75 = input.LA(1);

                        s = -1;
                        if ( (LA14_75=='\"'||LA14_75=='\\') ) {s = 121;}

                        else if ( ((LA14_75>='\u0000' && LA14_75<='!')||(LA14_75>='#' && LA14_75<='[')||(LA14_75>=']' && LA14_75<='\uFFFF')) ) {s = 80;}

                        if ( s>=0 ) return s;
                        break;
                    case 4 : 
                        int LA14_121 = input.LA(1);

                        s = -1;
                        if ( (LA14_121=='\"') ) {s = 77;}

                        else if ( (LA14_121=='\\') ) {s = 75;}

                        else if ( ((LA14_121>='\u0000' && LA14_121<='!')||(LA14_121>='#' && LA14_121<='[')||(LA14_121>=']' && LA14_121<='\uFFFF')) ) {s = 76;}

                        if ( s>=0 ) return s;
                        break;
                    case 5 : 
                        int LA14_76 = input.LA(1);

                        s = -1;
                        if ( (LA14_76=='\"') ) {s = 77;}

                        else if ( (LA14_76=='\\') ) {s = 75;}

                        else if ( ((LA14_76>='\u0000' && LA14_76<='!')||(LA14_76>='#' && LA14_76<='[')||(LA14_76>=']' && LA14_76<='\uFFFF')) ) {s = 76;}

                        if ( s>=0 ) return s;
                        break;
            }
            NoViableAltException nvae =
                new NoViableAltException(getDescription(), 14, _s, input);
            error(nvae);
            throw nvae;
        }
    }
 

}