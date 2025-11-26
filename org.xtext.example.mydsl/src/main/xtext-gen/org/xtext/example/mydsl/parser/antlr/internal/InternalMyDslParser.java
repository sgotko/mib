package org.xtext.example.mydsl.parser.antlr.internal;

import org.eclipse.xtext.*;
import org.eclipse.xtext.parser.*;
import org.eclipse.xtext.parser.impl.*;
import org.eclipse.emf.ecore.util.EcoreUtil;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.xtext.parser.antlr.AbstractInternalAntlrParser;
import org.eclipse.xtext.parser.antlr.XtextTokenStream;
import org.eclipse.xtext.parser.antlr.XtextTokenStream.HiddenTokens;
import org.eclipse.xtext.parser.antlr.AntlrDatatypeRuleToken;
import org.xtext.example.mydsl.services.MyDslGrammarAccess;



import org.antlr.runtime.*;
import java.util.Stack;
import java.util.List;
import java.util.ArrayList;

@SuppressWarnings("all")
public class InternalMyDslParser extends AbstractInternalAntlrParser {
    public static final String[] tokenNames = new String[] {
        "<invalid>", "<EOR>", "<DOWN>", "<UP>", "RULE_IDENTIFIER", "RULE_INT", "RULE_QUOTED_STRING", "RULE_ID", "RULE_STRING", "RULE_ML_COMMENT", "RULE_SL_COMMENT", "RULE_WS", "RULE_ANY_OTHER", "'{'", "'}'", "'DEFINITIONS'", "'::='", "'BEGIN'", "'END'", "'IMPORTS'", "','", "'FROM'", "'INTEGER'", "'OCTET'", "'STRING'", "'OBJECT'", "'IDENTIFIER'", "'BOOLEAN'", "'NULL'", "'IpAddress'", "'Counter32'", "'Gauge32'", "'TimeTicks'", "'Opaque'", "'SEQUENCE'", "'OF'", "'CHOICE'", "'MODULE-IDENTITY'", "'LAST-UPDATED'", "'ORGANIZATION'", "'CONTACT-INFO'", "'DESCRIPTION'", "'OBJECT-TYPE'", "'SYNTAX'", "'UNITS'", "'MAX-ACCESS'", "'STATUS'", "'REFERENCE'", "'IDENTITY'", "'REVISION'", "'not-accessible'", "'accessible-for-notify'", "'read-only'", "'read-write'", "'read-create'", "'current'", "'deprecated'", "'obsolete'"
    };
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


        public InternalMyDslParser(TokenStream input) {
            this(input, new RecognizerSharedState());
        }
        public InternalMyDslParser(TokenStream input, RecognizerSharedState state) {
            super(input, state);
             
        }
        

    public String[] getTokenNames() { return InternalMyDslParser.tokenNames; }
    public String getGrammarFileName() { return "InternalMyDsl.g"; }



     	private MyDslGrammarAccess grammarAccess;

        public InternalMyDslParser(TokenStream input, MyDslGrammarAccess grammarAccess) {
            this(input);
            this.grammarAccess = grammarAccess;
            registerRules(grammarAccess.getGrammar());
        }

        @Override
        protected String getFirstRuleName() {
        	return "Model";
       	}

       	@Override
       	protected MyDslGrammarAccess getGrammarAccess() {
       		return grammarAccess;
       	}




    // $ANTLR start "entryRuleModel"
    // InternalMyDsl.g:64:1: entryRuleModel returns [EObject current=null] : iv_ruleModel= ruleModel EOF ;
    public final EObject entryRuleModel() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleModel = null;


        try {
            // InternalMyDsl.g:64:46: (iv_ruleModel= ruleModel EOF )
            // InternalMyDsl.g:65:2: iv_ruleModel= ruleModel EOF
            {
             newCompositeNode(grammarAccess.getModelRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleModel=ruleModel();

            state._fsp--;

             current =iv_ruleModel; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleModel"


    // $ANTLR start "ruleModel"
    // InternalMyDsl.g:71:1: ruleModel returns [EObject current=null] : ( (lv_modules_0_0= ruleModule ) )* ;
    public final EObject ruleModel() throws RecognitionException {
        EObject current = null;

        EObject lv_modules_0_0 = null;



        	enterRule();

        try {
            // InternalMyDsl.g:77:2: ( ( (lv_modules_0_0= ruleModule ) )* )
            // InternalMyDsl.g:78:2: ( (lv_modules_0_0= ruleModule ) )*
            {
            // InternalMyDsl.g:78:2: ( (lv_modules_0_0= ruleModule ) )*
            loop1:
            do {
                int alt1=2;
                int LA1_0 = input.LA(1);

                if ( (LA1_0==RULE_IDENTIFIER) ) {
                    alt1=1;
                }


                switch (alt1) {
            	case 1 :
            	    // InternalMyDsl.g:79:3: (lv_modules_0_0= ruleModule )
            	    {
            	    // InternalMyDsl.g:79:3: (lv_modules_0_0= ruleModule )
            	    // InternalMyDsl.g:80:4: lv_modules_0_0= ruleModule
            	    {

            	    				newCompositeNode(grammarAccess.getModelAccess().getModulesModuleParserRuleCall_0());
            	    			
            	    pushFollow(FOLLOW_3);
            	    lv_modules_0_0=ruleModule();

            	    state._fsp--;


            	    				if (current==null) {
            	    					current = createModelElementForParent(grammarAccess.getModelRule());
            	    				}
            	    				add(
            	    					current,
            	    					"modules",
            	    					lv_modules_0_0,
            	    					"org.xtext.example.mydsl.MyDsl.Module");
            	    				afterParserOrEnumRuleCall();
            	    			

            	    }


            	    }
            	    break;

            	default :
            	    break loop1;
                }
            } while (true);


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleModel"


    // $ANTLR start "entryRuleModule"
    // InternalMyDsl.g:100:1: entryRuleModule returns [EObject current=null] : iv_ruleModule= ruleModule EOF ;
    public final EObject entryRuleModule() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleModule = null;


        try {
            // InternalMyDsl.g:100:47: (iv_ruleModule= ruleModule EOF )
            // InternalMyDsl.g:101:2: iv_ruleModule= ruleModule EOF
            {
             newCompositeNode(grammarAccess.getModuleRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleModule=ruleModule();

            state._fsp--;

             current =iv_ruleModule; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleModule"


    // $ANTLR start "ruleModule"
    // InternalMyDsl.g:107:1: ruleModule returns [EObject current=null] : ( ( (lv_moduleName_0_0= RULE_IDENTIFIER ) ) otherlv_1= '{' ( (lv_importedModules_2_0= ruleImportClause ) )* otherlv_3= '}' otherlv_4= 'DEFINITIONS' otherlv_5= '::=' otherlv_6= 'BEGIN' ( (lv_definitions_7_0= ruleDefinition ) )* otherlv_8= 'END' ) ;
    public final EObject ruleModule() throws RecognitionException {
        EObject current = null;

        Token lv_moduleName_0_0=null;
        Token otherlv_1=null;
        Token otherlv_3=null;
        Token otherlv_4=null;
        Token otherlv_5=null;
        Token otherlv_6=null;
        Token otherlv_8=null;
        EObject lv_importedModules_2_0 = null;

        EObject lv_definitions_7_0 = null;



        	enterRule();

        try {
            // InternalMyDsl.g:113:2: ( ( ( (lv_moduleName_0_0= RULE_IDENTIFIER ) ) otherlv_1= '{' ( (lv_importedModules_2_0= ruleImportClause ) )* otherlv_3= '}' otherlv_4= 'DEFINITIONS' otherlv_5= '::=' otherlv_6= 'BEGIN' ( (lv_definitions_7_0= ruleDefinition ) )* otherlv_8= 'END' ) )
            // InternalMyDsl.g:114:2: ( ( (lv_moduleName_0_0= RULE_IDENTIFIER ) ) otherlv_1= '{' ( (lv_importedModules_2_0= ruleImportClause ) )* otherlv_3= '}' otherlv_4= 'DEFINITIONS' otherlv_5= '::=' otherlv_6= 'BEGIN' ( (lv_definitions_7_0= ruleDefinition ) )* otherlv_8= 'END' )
            {
            // InternalMyDsl.g:114:2: ( ( (lv_moduleName_0_0= RULE_IDENTIFIER ) ) otherlv_1= '{' ( (lv_importedModules_2_0= ruleImportClause ) )* otherlv_3= '}' otherlv_4= 'DEFINITIONS' otherlv_5= '::=' otherlv_6= 'BEGIN' ( (lv_definitions_7_0= ruleDefinition ) )* otherlv_8= 'END' )
            // InternalMyDsl.g:115:3: ( (lv_moduleName_0_0= RULE_IDENTIFIER ) ) otherlv_1= '{' ( (lv_importedModules_2_0= ruleImportClause ) )* otherlv_3= '}' otherlv_4= 'DEFINITIONS' otherlv_5= '::=' otherlv_6= 'BEGIN' ( (lv_definitions_7_0= ruleDefinition ) )* otherlv_8= 'END'
            {
            // InternalMyDsl.g:115:3: ( (lv_moduleName_0_0= RULE_IDENTIFIER ) )
            // InternalMyDsl.g:116:4: (lv_moduleName_0_0= RULE_IDENTIFIER )
            {
            // InternalMyDsl.g:116:4: (lv_moduleName_0_0= RULE_IDENTIFIER )
            // InternalMyDsl.g:117:5: lv_moduleName_0_0= RULE_IDENTIFIER
            {
            lv_moduleName_0_0=(Token)match(input,RULE_IDENTIFIER,FOLLOW_4); 

            					newLeafNode(lv_moduleName_0_0, grammarAccess.getModuleAccess().getModuleNameIDENTIFIERTerminalRuleCall_0_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getModuleRule());
            					}
            					setWithLastConsumed(
            						current,
            						"moduleName",
            						lv_moduleName_0_0,
            						"org.xtext.example.mydsl.MyDsl.IDENTIFIER");
            				

            }


            }

            otherlv_1=(Token)match(input,13,FOLLOW_5); 

            			newLeafNode(otherlv_1, grammarAccess.getModuleAccess().getLeftCurlyBracketKeyword_1());
            		
            // InternalMyDsl.g:137:3: ( (lv_importedModules_2_0= ruleImportClause ) )*
            loop2:
            do {
                int alt2=2;
                int LA2_0 = input.LA(1);

                if ( (LA2_0==19) ) {
                    alt2=1;
                }


                switch (alt2) {
            	case 1 :
            	    // InternalMyDsl.g:138:4: (lv_importedModules_2_0= ruleImportClause )
            	    {
            	    // InternalMyDsl.g:138:4: (lv_importedModules_2_0= ruleImportClause )
            	    // InternalMyDsl.g:139:5: lv_importedModules_2_0= ruleImportClause
            	    {

            	    					newCompositeNode(grammarAccess.getModuleAccess().getImportedModulesImportClauseParserRuleCall_2_0());
            	    				
            	    pushFollow(FOLLOW_5);
            	    lv_importedModules_2_0=ruleImportClause();

            	    state._fsp--;


            	    					if (current==null) {
            	    						current = createModelElementForParent(grammarAccess.getModuleRule());
            	    					}
            	    					add(
            	    						current,
            	    						"importedModules",
            	    						lv_importedModules_2_0,
            	    						"org.xtext.example.mydsl.MyDsl.ImportClause");
            	    					afterParserOrEnumRuleCall();
            	    				

            	    }


            	    }
            	    break;

            	default :
            	    break loop2;
                }
            } while (true);

            otherlv_3=(Token)match(input,14,FOLLOW_6); 

            			newLeafNode(otherlv_3, grammarAccess.getModuleAccess().getRightCurlyBracketKeyword_3());
            		
            otherlv_4=(Token)match(input,15,FOLLOW_7); 

            			newLeafNode(otherlv_4, grammarAccess.getModuleAccess().getDEFINITIONSKeyword_4());
            		
            otherlv_5=(Token)match(input,16,FOLLOW_8); 

            			newLeafNode(otherlv_5, grammarAccess.getModuleAccess().getColonColonEqualsSignKeyword_5());
            		
            otherlv_6=(Token)match(input,17,FOLLOW_9); 

            			newLeafNode(otherlv_6, grammarAccess.getModuleAccess().getBEGINKeyword_6());
            		
            // InternalMyDsl.g:172:3: ( (lv_definitions_7_0= ruleDefinition ) )*
            loop3:
            do {
                int alt3=2;
                int LA3_0 = input.LA(1);

                if ( (LA3_0==RULE_IDENTIFIER) ) {
                    alt3=1;
                }


                switch (alt3) {
            	case 1 :
            	    // InternalMyDsl.g:173:4: (lv_definitions_7_0= ruleDefinition )
            	    {
            	    // InternalMyDsl.g:173:4: (lv_definitions_7_0= ruleDefinition )
            	    // InternalMyDsl.g:174:5: lv_definitions_7_0= ruleDefinition
            	    {

            	    					newCompositeNode(grammarAccess.getModuleAccess().getDefinitionsDefinitionParserRuleCall_7_0());
            	    				
            	    pushFollow(FOLLOW_9);
            	    lv_definitions_7_0=ruleDefinition();

            	    state._fsp--;


            	    					if (current==null) {
            	    						current = createModelElementForParent(grammarAccess.getModuleRule());
            	    					}
            	    					add(
            	    						current,
            	    						"definitions",
            	    						lv_definitions_7_0,
            	    						"org.xtext.example.mydsl.MyDsl.Definition");
            	    					afterParserOrEnumRuleCall();
            	    				

            	    }


            	    }
            	    break;

            	default :
            	    break loop3;
                }
            } while (true);

            otherlv_8=(Token)match(input,18,FOLLOW_2); 

            			newLeafNode(otherlv_8, grammarAccess.getModuleAccess().getENDKeyword_8());
            		

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleModule"


    // $ANTLR start "entryRuleImportClause"
    // InternalMyDsl.g:199:1: entryRuleImportClause returns [EObject current=null] : iv_ruleImportClause= ruleImportClause EOF ;
    public final EObject entryRuleImportClause() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleImportClause = null;


        try {
            // InternalMyDsl.g:199:53: (iv_ruleImportClause= ruleImportClause EOF )
            // InternalMyDsl.g:200:2: iv_ruleImportClause= ruleImportClause EOF
            {
             newCompositeNode(grammarAccess.getImportClauseRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleImportClause=ruleImportClause();

            state._fsp--;

             current =iv_ruleImportClause; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleImportClause"


    // $ANTLR start "ruleImportClause"
    // InternalMyDsl.g:206:1: ruleImportClause returns [EObject current=null] : (otherlv_0= 'IMPORTS' ( (lv_importedSymbols_1_0= RULE_IDENTIFIER ) ) (otherlv_2= ',' ( (lv_importedSymbols_3_0= RULE_IDENTIFIER ) ) )* otherlv_4= 'FROM' ( (lv_importedModule_5_0= RULE_IDENTIFIER ) ) ) ;
    public final EObject ruleImportClause() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_importedSymbols_1_0=null;
        Token otherlv_2=null;
        Token lv_importedSymbols_3_0=null;
        Token otherlv_4=null;
        Token lv_importedModule_5_0=null;


        	enterRule();

        try {
            // InternalMyDsl.g:212:2: ( (otherlv_0= 'IMPORTS' ( (lv_importedSymbols_1_0= RULE_IDENTIFIER ) ) (otherlv_2= ',' ( (lv_importedSymbols_3_0= RULE_IDENTIFIER ) ) )* otherlv_4= 'FROM' ( (lv_importedModule_5_0= RULE_IDENTIFIER ) ) ) )
            // InternalMyDsl.g:213:2: (otherlv_0= 'IMPORTS' ( (lv_importedSymbols_1_0= RULE_IDENTIFIER ) ) (otherlv_2= ',' ( (lv_importedSymbols_3_0= RULE_IDENTIFIER ) ) )* otherlv_4= 'FROM' ( (lv_importedModule_5_0= RULE_IDENTIFIER ) ) )
            {
            // InternalMyDsl.g:213:2: (otherlv_0= 'IMPORTS' ( (lv_importedSymbols_1_0= RULE_IDENTIFIER ) ) (otherlv_2= ',' ( (lv_importedSymbols_3_0= RULE_IDENTIFIER ) ) )* otherlv_4= 'FROM' ( (lv_importedModule_5_0= RULE_IDENTIFIER ) ) )
            // InternalMyDsl.g:214:3: otherlv_0= 'IMPORTS' ( (lv_importedSymbols_1_0= RULE_IDENTIFIER ) ) (otherlv_2= ',' ( (lv_importedSymbols_3_0= RULE_IDENTIFIER ) ) )* otherlv_4= 'FROM' ( (lv_importedModule_5_0= RULE_IDENTIFIER ) )
            {
            otherlv_0=(Token)match(input,19,FOLLOW_10); 

            			newLeafNode(otherlv_0, grammarAccess.getImportClauseAccess().getIMPORTSKeyword_0());
            		
            // InternalMyDsl.g:218:3: ( (lv_importedSymbols_1_0= RULE_IDENTIFIER ) )
            // InternalMyDsl.g:219:4: (lv_importedSymbols_1_0= RULE_IDENTIFIER )
            {
            // InternalMyDsl.g:219:4: (lv_importedSymbols_1_0= RULE_IDENTIFIER )
            // InternalMyDsl.g:220:5: lv_importedSymbols_1_0= RULE_IDENTIFIER
            {
            lv_importedSymbols_1_0=(Token)match(input,RULE_IDENTIFIER,FOLLOW_11); 

            					newLeafNode(lv_importedSymbols_1_0, grammarAccess.getImportClauseAccess().getImportedSymbolsIDENTIFIERTerminalRuleCall_1_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getImportClauseRule());
            					}
            					addWithLastConsumed(
            						current,
            						"importedSymbols",
            						lv_importedSymbols_1_0,
            						"org.xtext.example.mydsl.MyDsl.IDENTIFIER");
            				

            }


            }

            // InternalMyDsl.g:236:3: (otherlv_2= ',' ( (lv_importedSymbols_3_0= RULE_IDENTIFIER ) ) )*
            loop4:
            do {
                int alt4=2;
                int LA4_0 = input.LA(1);

                if ( (LA4_0==20) ) {
                    alt4=1;
                }


                switch (alt4) {
            	case 1 :
            	    // InternalMyDsl.g:237:4: otherlv_2= ',' ( (lv_importedSymbols_3_0= RULE_IDENTIFIER ) )
            	    {
            	    otherlv_2=(Token)match(input,20,FOLLOW_10); 

            	    				newLeafNode(otherlv_2, grammarAccess.getImportClauseAccess().getCommaKeyword_2_0());
            	    			
            	    // InternalMyDsl.g:241:4: ( (lv_importedSymbols_3_0= RULE_IDENTIFIER ) )
            	    // InternalMyDsl.g:242:5: (lv_importedSymbols_3_0= RULE_IDENTIFIER )
            	    {
            	    // InternalMyDsl.g:242:5: (lv_importedSymbols_3_0= RULE_IDENTIFIER )
            	    // InternalMyDsl.g:243:6: lv_importedSymbols_3_0= RULE_IDENTIFIER
            	    {
            	    lv_importedSymbols_3_0=(Token)match(input,RULE_IDENTIFIER,FOLLOW_11); 

            	    						newLeafNode(lv_importedSymbols_3_0, grammarAccess.getImportClauseAccess().getImportedSymbolsIDENTIFIERTerminalRuleCall_2_1_0());
            	    					

            	    						if (current==null) {
            	    							current = createModelElement(grammarAccess.getImportClauseRule());
            	    						}
            	    						addWithLastConsumed(
            	    							current,
            	    							"importedSymbols",
            	    							lv_importedSymbols_3_0,
            	    							"org.xtext.example.mydsl.MyDsl.IDENTIFIER");
            	    					

            	    }


            	    }


            	    }
            	    break;

            	default :
            	    break loop4;
                }
            } while (true);

            otherlv_4=(Token)match(input,21,FOLLOW_10); 

            			newLeafNode(otherlv_4, grammarAccess.getImportClauseAccess().getFROMKeyword_3());
            		
            // InternalMyDsl.g:264:3: ( (lv_importedModule_5_0= RULE_IDENTIFIER ) )
            // InternalMyDsl.g:265:4: (lv_importedModule_5_0= RULE_IDENTIFIER )
            {
            // InternalMyDsl.g:265:4: (lv_importedModule_5_0= RULE_IDENTIFIER )
            // InternalMyDsl.g:266:5: lv_importedModule_5_0= RULE_IDENTIFIER
            {
            lv_importedModule_5_0=(Token)match(input,RULE_IDENTIFIER,FOLLOW_2); 

            					newLeafNode(lv_importedModule_5_0, grammarAccess.getImportClauseAccess().getImportedModuleIDENTIFIERTerminalRuleCall_4_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getImportClauseRule());
            					}
            					setWithLastConsumed(
            						current,
            						"importedModule",
            						lv_importedModule_5_0,
            						"org.xtext.example.mydsl.MyDsl.IDENTIFIER");
            				

            }


            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleImportClause"


    // $ANTLR start "entryRuleDefinition"
    // InternalMyDsl.g:286:1: entryRuleDefinition returns [EObject current=null] : iv_ruleDefinition= ruleDefinition EOF ;
    public final EObject entryRuleDefinition() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleDefinition = null;


        try {
            // InternalMyDsl.g:286:51: (iv_ruleDefinition= ruleDefinition EOF )
            // InternalMyDsl.g:287:2: iv_ruleDefinition= ruleDefinition EOF
            {
             newCompositeNode(grammarAccess.getDefinitionRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleDefinition=ruleDefinition();

            state._fsp--;

             current =iv_ruleDefinition; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleDefinition"


    // $ANTLR start "ruleDefinition"
    // InternalMyDsl.g:293:1: ruleDefinition returns [EObject current=null] : ( ( (lv_type_0_0= ruleTypeDefinition ) ) | ( (lv_value_1_0= ruleValueDefinition ) ) | ( (lv_objectIdentity_2_0= ruleObjectIdentityDefinition ) ) | ( (lv_objectType_3_0= ruleObjectTypeDefinition ) ) | ( (lv_moduleIdentity_4_0= ruleModuleIdentityDefinition ) ) ) ;
    public final EObject ruleDefinition() throws RecognitionException {
        EObject current = null;

        EObject lv_type_0_0 = null;

        EObject lv_value_1_0 = null;

        EObject lv_objectIdentity_2_0 = null;

        EObject lv_objectType_3_0 = null;

        EObject lv_moduleIdentity_4_0 = null;



        	enterRule();

        try {
            // InternalMyDsl.g:299:2: ( ( ( (lv_type_0_0= ruleTypeDefinition ) ) | ( (lv_value_1_0= ruleValueDefinition ) ) | ( (lv_objectIdentity_2_0= ruleObjectIdentityDefinition ) ) | ( (lv_objectType_3_0= ruleObjectTypeDefinition ) ) | ( (lv_moduleIdentity_4_0= ruleModuleIdentityDefinition ) ) ) )
            // InternalMyDsl.g:300:2: ( ( (lv_type_0_0= ruleTypeDefinition ) ) | ( (lv_value_1_0= ruleValueDefinition ) ) | ( (lv_objectIdentity_2_0= ruleObjectIdentityDefinition ) ) | ( (lv_objectType_3_0= ruleObjectTypeDefinition ) ) | ( (lv_moduleIdentity_4_0= ruleModuleIdentityDefinition ) ) )
            {
            // InternalMyDsl.g:300:2: ( ( (lv_type_0_0= ruleTypeDefinition ) ) | ( (lv_value_1_0= ruleValueDefinition ) ) | ( (lv_objectIdentity_2_0= ruleObjectIdentityDefinition ) ) | ( (lv_objectType_3_0= ruleObjectTypeDefinition ) ) | ( (lv_moduleIdentity_4_0= ruleModuleIdentityDefinition ) ) )
            int alt5=5;
            int LA5_0 = input.LA(1);

            if ( (LA5_0==RULE_IDENTIFIER) ) {
                switch ( input.LA(2) ) {
                case 42:
                    {
                    alt5=4;
                    }
                    break;
                case 16:
                    {
                    int LA5_3 = input.LA(3);

                    if ( (LA5_3==RULE_IDENTIFIER||(LA5_3>=22 && LA5_3<=23)||LA5_3==25||(LA5_3>=27 && LA5_3<=34)||LA5_3==36) ) {
                        alt5=1;
                    }
                    else if ( (LA5_3==RULE_INT||LA5_3==13) ) {
                        alt5=2;
                    }
                    else {
                        NoViableAltException nvae =
                            new NoViableAltException("", 5, 3, input);

                        throw nvae;
                    }
                    }
                    break;
                case 25:
                    {
                    alt5=3;
                    }
                    break;
                case 37:
                    {
                    alt5=5;
                    }
                    break;
                default:
                    NoViableAltException nvae =
                        new NoViableAltException("", 5, 1, input);

                    throw nvae;
                }

            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 5, 0, input);

                throw nvae;
            }
            switch (alt5) {
                case 1 :
                    // InternalMyDsl.g:301:3: ( (lv_type_0_0= ruleTypeDefinition ) )
                    {
                    // InternalMyDsl.g:301:3: ( (lv_type_0_0= ruleTypeDefinition ) )
                    // InternalMyDsl.g:302:4: (lv_type_0_0= ruleTypeDefinition )
                    {
                    // InternalMyDsl.g:302:4: (lv_type_0_0= ruleTypeDefinition )
                    // InternalMyDsl.g:303:5: lv_type_0_0= ruleTypeDefinition
                    {

                    					newCompositeNode(grammarAccess.getDefinitionAccess().getTypeTypeDefinitionParserRuleCall_0_0());
                    				
                    pushFollow(FOLLOW_2);
                    lv_type_0_0=ruleTypeDefinition();

                    state._fsp--;


                    					if (current==null) {
                    						current = createModelElementForParent(grammarAccess.getDefinitionRule());
                    					}
                    					set(
                    						current,
                    						"type",
                    						lv_type_0_0,
                    						"org.xtext.example.mydsl.MyDsl.TypeDefinition");
                    					afterParserOrEnumRuleCall();
                    				

                    }


                    }


                    }
                    break;
                case 2 :
                    // InternalMyDsl.g:321:3: ( (lv_value_1_0= ruleValueDefinition ) )
                    {
                    // InternalMyDsl.g:321:3: ( (lv_value_1_0= ruleValueDefinition ) )
                    // InternalMyDsl.g:322:4: (lv_value_1_0= ruleValueDefinition )
                    {
                    // InternalMyDsl.g:322:4: (lv_value_1_0= ruleValueDefinition )
                    // InternalMyDsl.g:323:5: lv_value_1_0= ruleValueDefinition
                    {

                    					newCompositeNode(grammarAccess.getDefinitionAccess().getValueValueDefinitionParserRuleCall_1_0());
                    				
                    pushFollow(FOLLOW_2);
                    lv_value_1_0=ruleValueDefinition();

                    state._fsp--;


                    					if (current==null) {
                    						current = createModelElementForParent(grammarAccess.getDefinitionRule());
                    					}
                    					set(
                    						current,
                    						"value",
                    						lv_value_1_0,
                    						"org.xtext.example.mydsl.MyDsl.ValueDefinition");
                    					afterParserOrEnumRuleCall();
                    				

                    }


                    }


                    }
                    break;
                case 3 :
                    // InternalMyDsl.g:341:3: ( (lv_objectIdentity_2_0= ruleObjectIdentityDefinition ) )
                    {
                    // InternalMyDsl.g:341:3: ( (lv_objectIdentity_2_0= ruleObjectIdentityDefinition ) )
                    // InternalMyDsl.g:342:4: (lv_objectIdentity_2_0= ruleObjectIdentityDefinition )
                    {
                    // InternalMyDsl.g:342:4: (lv_objectIdentity_2_0= ruleObjectIdentityDefinition )
                    // InternalMyDsl.g:343:5: lv_objectIdentity_2_0= ruleObjectIdentityDefinition
                    {

                    					newCompositeNode(grammarAccess.getDefinitionAccess().getObjectIdentityObjectIdentityDefinitionParserRuleCall_2_0());
                    				
                    pushFollow(FOLLOW_2);
                    lv_objectIdentity_2_0=ruleObjectIdentityDefinition();

                    state._fsp--;


                    					if (current==null) {
                    						current = createModelElementForParent(grammarAccess.getDefinitionRule());
                    					}
                    					set(
                    						current,
                    						"objectIdentity",
                    						lv_objectIdentity_2_0,
                    						"org.xtext.example.mydsl.MyDsl.ObjectIdentityDefinition");
                    					afterParserOrEnumRuleCall();
                    				

                    }


                    }


                    }
                    break;
                case 4 :
                    // InternalMyDsl.g:361:3: ( (lv_objectType_3_0= ruleObjectTypeDefinition ) )
                    {
                    // InternalMyDsl.g:361:3: ( (lv_objectType_3_0= ruleObjectTypeDefinition ) )
                    // InternalMyDsl.g:362:4: (lv_objectType_3_0= ruleObjectTypeDefinition )
                    {
                    // InternalMyDsl.g:362:4: (lv_objectType_3_0= ruleObjectTypeDefinition )
                    // InternalMyDsl.g:363:5: lv_objectType_3_0= ruleObjectTypeDefinition
                    {

                    					newCompositeNode(grammarAccess.getDefinitionAccess().getObjectTypeObjectTypeDefinitionParserRuleCall_3_0());
                    				
                    pushFollow(FOLLOW_2);
                    lv_objectType_3_0=ruleObjectTypeDefinition();

                    state._fsp--;


                    					if (current==null) {
                    						current = createModelElementForParent(grammarAccess.getDefinitionRule());
                    					}
                    					set(
                    						current,
                    						"objectType",
                    						lv_objectType_3_0,
                    						"org.xtext.example.mydsl.MyDsl.ObjectTypeDefinition");
                    					afterParserOrEnumRuleCall();
                    				

                    }


                    }


                    }
                    break;
                case 5 :
                    // InternalMyDsl.g:381:3: ( (lv_moduleIdentity_4_0= ruleModuleIdentityDefinition ) )
                    {
                    // InternalMyDsl.g:381:3: ( (lv_moduleIdentity_4_0= ruleModuleIdentityDefinition ) )
                    // InternalMyDsl.g:382:4: (lv_moduleIdentity_4_0= ruleModuleIdentityDefinition )
                    {
                    // InternalMyDsl.g:382:4: (lv_moduleIdentity_4_0= ruleModuleIdentityDefinition )
                    // InternalMyDsl.g:383:5: lv_moduleIdentity_4_0= ruleModuleIdentityDefinition
                    {

                    					newCompositeNode(grammarAccess.getDefinitionAccess().getModuleIdentityModuleIdentityDefinitionParserRuleCall_4_0());
                    				
                    pushFollow(FOLLOW_2);
                    lv_moduleIdentity_4_0=ruleModuleIdentityDefinition();

                    state._fsp--;


                    					if (current==null) {
                    						current = createModelElementForParent(grammarAccess.getDefinitionRule());
                    					}
                    					set(
                    						current,
                    						"moduleIdentity",
                    						lv_moduleIdentity_4_0,
                    						"org.xtext.example.mydsl.MyDsl.ModuleIdentityDefinition");
                    					afterParserOrEnumRuleCall();
                    				

                    }


                    }


                    }
                    break;

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleDefinition"


    // $ANTLR start "entryRuleTypeDefinition"
    // InternalMyDsl.g:404:1: entryRuleTypeDefinition returns [EObject current=null] : iv_ruleTypeDefinition= ruleTypeDefinition EOF ;
    public final EObject entryRuleTypeDefinition() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleTypeDefinition = null;


        try {
            // InternalMyDsl.g:404:55: (iv_ruleTypeDefinition= ruleTypeDefinition EOF )
            // InternalMyDsl.g:405:2: iv_ruleTypeDefinition= ruleTypeDefinition EOF
            {
             newCompositeNode(grammarAccess.getTypeDefinitionRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleTypeDefinition=ruleTypeDefinition();

            state._fsp--;

             current =iv_ruleTypeDefinition; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleTypeDefinition"


    // $ANTLR start "ruleTypeDefinition"
    // InternalMyDsl.g:411:1: ruleTypeDefinition returns [EObject current=null] : ( ( (lv_name_0_0= RULE_IDENTIFIER ) ) otherlv_1= '::=' ( (lv_type_2_0= ruleType ) ) ) ;
    public final EObject ruleTypeDefinition() throws RecognitionException {
        EObject current = null;

        Token lv_name_0_0=null;
        Token otherlv_1=null;
        EObject lv_type_2_0 = null;



        	enterRule();

        try {
            // InternalMyDsl.g:417:2: ( ( ( (lv_name_0_0= RULE_IDENTIFIER ) ) otherlv_1= '::=' ( (lv_type_2_0= ruleType ) ) ) )
            // InternalMyDsl.g:418:2: ( ( (lv_name_0_0= RULE_IDENTIFIER ) ) otherlv_1= '::=' ( (lv_type_2_0= ruleType ) ) )
            {
            // InternalMyDsl.g:418:2: ( ( (lv_name_0_0= RULE_IDENTIFIER ) ) otherlv_1= '::=' ( (lv_type_2_0= ruleType ) ) )
            // InternalMyDsl.g:419:3: ( (lv_name_0_0= RULE_IDENTIFIER ) ) otherlv_1= '::=' ( (lv_type_2_0= ruleType ) )
            {
            // InternalMyDsl.g:419:3: ( (lv_name_0_0= RULE_IDENTIFIER ) )
            // InternalMyDsl.g:420:4: (lv_name_0_0= RULE_IDENTIFIER )
            {
            // InternalMyDsl.g:420:4: (lv_name_0_0= RULE_IDENTIFIER )
            // InternalMyDsl.g:421:5: lv_name_0_0= RULE_IDENTIFIER
            {
            lv_name_0_0=(Token)match(input,RULE_IDENTIFIER,FOLLOW_7); 

            					newLeafNode(lv_name_0_0, grammarAccess.getTypeDefinitionAccess().getNameIDENTIFIERTerminalRuleCall_0_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getTypeDefinitionRule());
            					}
            					setWithLastConsumed(
            						current,
            						"name",
            						lv_name_0_0,
            						"org.xtext.example.mydsl.MyDsl.IDENTIFIER");
            				

            }


            }

            otherlv_1=(Token)match(input,16,FOLLOW_12); 

            			newLeafNode(otherlv_1, grammarAccess.getTypeDefinitionAccess().getColonColonEqualsSignKeyword_1());
            		
            // InternalMyDsl.g:441:3: ( (lv_type_2_0= ruleType ) )
            // InternalMyDsl.g:442:4: (lv_type_2_0= ruleType )
            {
            // InternalMyDsl.g:442:4: (lv_type_2_0= ruleType )
            // InternalMyDsl.g:443:5: lv_type_2_0= ruleType
            {

            					newCompositeNode(grammarAccess.getTypeDefinitionAccess().getTypeTypeParserRuleCall_2_0());
            				
            pushFollow(FOLLOW_2);
            lv_type_2_0=ruleType();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getTypeDefinitionRule());
            					}
            					set(
            						current,
            						"type",
            						lv_type_2_0,
            						"org.xtext.example.mydsl.MyDsl.Type");
            					afterParserOrEnumRuleCall();
            				

            }


            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleTypeDefinition"


    // $ANTLR start "entryRuleType"
    // InternalMyDsl.g:464:1: entryRuleType returns [EObject current=null] : iv_ruleType= ruleType EOF ;
    public final EObject entryRuleType() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleType = null;


        try {
            // InternalMyDsl.g:464:45: (iv_ruleType= ruleType EOF )
            // InternalMyDsl.g:465:2: iv_ruleType= ruleType EOF
            {
             newCompositeNode(grammarAccess.getTypeRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleType=ruleType();

            state._fsp--;

             current =iv_ruleType; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleType"


    // $ANTLR start "ruleType"
    // InternalMyDsl.g:471:1: ruleType returns [EObject current=null] : ( ( () ( (lv_builtin_1_0= ruleBuiltinType ) ) ) | ( (lv_defined_2_0= ruleDefinedType ) ) | ( (lv_sequence_3_0= ruleSequenceType ) ) | ( (lv_sequenceOf_4_0= ruleSequenceOfType ) ) | ( (lv_choice_5_0= ruleChoiceType ) ) ) ;
    public final EObject ruleType() throws RecognitionException {
        EObject current = null;

        EObject lv_builtin_1_0 = null;

        EObject lv_defined_2_0 = null;

        EObject lv_sequence_3_0 = null;

        EObject lv_sequenceOf_4_0 = null;

        EObject lv_choice_5_0 = null;



        	enterRule();

        try {
            // InternalMyDsl.g:477:2: ( ( ( () ( (lv_builtin_1_0= ruleBuiltinType ) ) ) | ( (lv_defined_2_0= ruleDefinedType ) ) | ( (lv_sequence_3_0= ruleSequenceType ) ) | ( (lv_sequenceOf_4_0= ruleSequenceOfType ) ) | ( (lv_choice_5_0= ruleChoiceType ) ) ) )
            // InternalMyDsl.g:478:2: ( ( () ( (lv_builtin_1_0= ruleBuiltinType ) ) ) | ( (lv_defined_2_0= ruleDefinedType ) ) | ( (lv_sequence_3_0= ruleSequenceType ) ) | ( (lv_sequenceOf_4_0= ruleSequenceOfType ) ) | ( (lv_choice_5_0= ruleChoiceType ) ) )
            {
            // InternalMyDsl.g:478:2: ( ( () ( (lv_builtin_1_0= ruleBuiltinType ) ) ) | ( (lv_defined_2_0= ruleDefinedType ) ) | ( (lv_sequence_3_0= ruleSequenceType ) ) | ( (lv_sequenceOf_4_0= ruleSequenceOfType ) ) | ( (lv_choice_5_0= ruleChoiceType ) ) )
            int alt6=5;
            switch ( input.LA(1) ) {
            case 22:
            case 23:
            case 25:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
                {
                alt6=1;
                }
                break;
            case RULE_IDENTIFIER:
                {
                alt6=2;
                }
                break;
            case 34:
                {
                int LA6_3 = input.LA(2);

                if ( (LA6_3==35) ) {
                    alt6=4;
                }
                else if ( (LA6_3==13) ) {
                    alt6=3;
                }
                else {
                    NoViableAltException nvae =
                        new NoViableAltException("", 6, 3, input);

                    throw nvae;
                }
                }
                break;
            case 36:
                {
                alt6=5;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 6, 0, input);

                throw nvae;
            }

            switch (alt6) {
                case 1 :
                    // InternalMyDsl.g:479:3: ( () ( (lv_builtin_1_0= ruleBuiltinType ) ) )
                    {
                    // InternalMyDsl.g:479:3: ( () ( (lv_builtin_1_0= ruleBuiltinType ) ) )
                    // InternalMyDsl.g:480:4: () ( (lv_builtin_1_0= ruleBuiltinType ) )
                    {
                    // InternalMyDsl.g:480:4: ()
                    // InternalMyDsl.g:481:5: 
                    {

                    					current = forceCreateModelElement(
                    						grammarAccess.getTypeAccess().getTypeAction_0_0(),
                    						current);
                    				

                    }

                    // InternalMyDsl.g:487:4: ( (lv_builtin_1_0= ruleBuiltinType ) )
                    // InternalMyDsl.g:488:5: (lv_builtin_1_0= ruleBuiltinType )
                    {
                    // InternalMyDsl.g:488:5: (lv_builtin_1_0= ruleBuiltinType )
                    // InternalMyDsl.g:489:6: lv_builtin_1_0= ruleBuiltinType
                    {

                    						newCompositeNode(grammarAccess.getTypeAccess().getBuiltinBuiltinTypeParserRuleCall_0_1_0());
                    					
                    pushFollow(FOLLOW_2);
                    lv_builtin_1_0=ruleBuiltinType();

                    state._fsp--;


                    						if (current==null) {
                    							current = createModelElementForParent(grammarAccess.getTypeRule());
                    						}
                    						set(
                    							current,
                    							"builtin",
                    							lv_builtin_1_0,
                    							"org.xtext.example.mydsl.MyDsl.BuiltinType");
                    						afterParserOrEnumRuleCall();
                    					

                    }


                    }


                    }


                    }
                    break;
                case 2 :
                    // InternalMyDsl.g:508:3: ( (lv_defined_2_0= ruleDefinedType ) )
                    {
                    // InternalMyDsl.g:508:3: ( (lv_defined_2_0= ruleDefinedType ) )
                    // InternalMyDsl.g:509:4: (lv_defined_2_0= ruleDefinedType )
                    {
                    // InternalMyDsl.g:509:4: (lv_defined_2_0= ruleDefinedType )
                    // InternalMyDsl.g:510:5: lv_defined_2_0= ruleDefinedType
                    {

                    					newCompositeNode(grammarAccess.getTypeAccess().getDefinedDefinedTypeParserRuleCall_1_0());
                    				
                    pushFollow(FOLLOW_2);
                    lv_defined_2_0=ruleDefinedType();

                    state._fsp--;


                    					if (current==null) {
                    						current = createModelElementForParent(grammarAccess.getTypeRule());
                    					}
                    					set(
                    						current,
                    						"defined",
                    						lv_defined_2_0,
                    						"org.xtext.example.mydsl.MyDsl.DefinedType");
                    					afterParserOrEnumRuleCall();
                    				

                    }


                    }


                    }
                    break;
                case 3 :
                    // InternalMyDsl.g:528:3: ( (lv_sequence_3_0= ruleSequenceType ) )
                    {
                    // InternalMyDsl.g:528:3: ( (lv_sequence_3_0= ruleSequenceType ) )
                    // InternalMyDsl.g:529:4: (lv_sequence_3_0= ruleSequenceType )
                    {
                    // InternalMyDsl.g:529:4: (lv_sequence_3_0= ruleSequenceType )
                    // InternalMyDsl.g:530:5: lv_sequence_3_0= ruleSequenceType
                    {

                    					newCompositeNode(grammarAccess.getTypeAccess().getSequenceSequenceTypeParserRuleCall_2_0());
                    				
                    pushFollow(FOLLOW_2);
                    lv_sequence_3_0=ruleSequenceType();

                    state._fsp--;


                    					if (current==null) {
                    						current = createModelElementForParent(grammarAccess.getTypeRule());
                    					}
                    					set(
                    						current,
                    						"sequence",
                    						lv_sequence_3_0,
                    						"org.xtext.example.mydsl.MyDsl.SequenceType");
                    					afterParserOrEnumRuleCall();
                    				

                    }


                    }


                    }
                    break;
                case 4 :
                    // InternalMyDsl.g:548:3: ( (lv_sequenceOf_4_0= ruleSequenceOfType ) )
                    {
                    // InternalMyDsl.g:548:3: ( (lv_sequenceOf_4_0= ruleSequenceOfType ) )
                    // InternalMyDsl.g:549:4: (lv_sequenceOf_4_0= ruleSequenceOfType )
                    {
                    // InternalMyDsl.g:549:4: (lv_sequenceOf_4_0= ruleSequenceOfType )
                    // InternalMyDsl.g:550:5: lv_sequenceOf_4_0= ruleSequenceOfType
                    {

                    					newCompositeNode(grammarAccess.getTypeAccess().getSequenceOfSequenceOfTypeParserRuleCall_3_0());
                    				
                    pushFollow(FOLLOW_2);
                    lv_sequenceOf_4_0=ruleSequenceOfType();

                    state._fsp--;


                    					if (current==null) {
                    						current = createModelElementForParent(grammarAccess.getTypeRule());
                    					}
                    					set(
                    						current,
                    						"sequenceOf",
                    						lv_sequenceOf_4_0,
                    						"org.xtext.example.mydsl.MyDsl.SequenceOfType");
                    					afterParserOrEnumRuleCall();
                    				

                    }


                    }


                    }
                    break;
                case 5 :
                    // InternalMyDsl.g:568:3: ( (lv_choice_5_0= ruleChoiceType ) )
                    {
                    // InternalMyDsl.g:568:3: ( (lv_choice_5_0= ruleChoiceType ) )
                    // InternalMyDsl.g:569:4: (lv_choice_5_0= ruleChoiceType )
                    {
                    // InternalMyDsl.g:569:4: (lv_choice_5_0= ruleChoiceType )
                    // InternalMyDsl.g:570:5: lv_choice_5_0= ruleChoiceType
                    {

                    					newCompositeNode(grammarAccess.getTypeAccess().getChoiceChoiceTypeParserRuleCall_4_0());
                    				
                    pushFollow(FOLLOW_2);
                    lv_choice_5_0=ruleChoiceType();

                    state._fsp--;


                    					if (current==null) {
                    						current = createModelElementForParent(grammarAccess.getTypeRule());
                    					}
                    					set(
                    						current,
                    						"choice",
                    						lv_choice_5_0,
                    						"org.xtext.example.mydsl.MyDsl.ChoiceType");
                    					afterParserOrEnumRuleCall();
                    				

                    }


                    }


                    }
                    break;

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleType"


    // $ANTLR start "entryRuleBuiltinType"
    // InternalMyDsl.g:591:1: entryRuleBuiltinType returns [EObject current=null] : iv_ruleBuiltinType= ruleBuiltinType EOF ;
    public final EObject entryRuleBuiltinType() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleBuiltinType = null;


        try {
            // InternalMyDsl.g:591:52: (iv_ruleBuiltinType= ruleBuiltinType EOF )
            // InternalMyDsl.g:592:2: iv_ruleBuiltinType= ruleBuiltinType EOF
            {
             newCompositeNode(grammarAccess.getBuiltinTypeRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleBuiltinType=ruleBuiltinType();

            state._fsp--;

             current =iv_ruleBuiltinType; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleBuiltinType"


    // $ANTLR start "ruleBuiltinType"
    // InternalMyDsl.g:598:1: ruleBuiltinType returns [EObject current=null] : ( ( (lv_integer_0_0= 'INTEGER' ) ) | ( ( (lv_octetString_1_0= 'OCTET' ) ) otherlv_2= 'STRING' ) | ( ( (lv_objectIdentifier_3_0= 'OBJECT' ) ) otherlv_4= 'IDENTIFIER' ) | ( (lv_boolean_5_0= 'BOOLEAN' ) ) | ( (lv_null_6_0= 'NULL' ) ) | ( (lv_ipAddress_7_0= 'IpAddress' ) ) | ( (lv_counter32_8_0= 'Counter32' ) ) | ( (lv_gauge32_9_0= 'Gauge32' ) ) | ( (lv_timeTicks_10_0= 'TimeTicks' ) ) | ( (lv_opaque_11_0= 'Opaque' ) ) ) ;
    public final EObject ruleBuiltinType() throws RecognitionException {
        EObject current = null;

        Token lv_integer_0_0=null;
        Token lv_octetString_1_0=null;
        Token otherlv_2=null;
        Token lv_objectIdentifier_3_0=null;
        Token otherlv_4=null;
        Token lv_boolean_5_0=null;
        Token lv_null_6_0=null;
        Token lv_ipAddress_7_0=null;
        Token lv_counter32_8_0=null;
        Token lv_gauge32_9_0=null;
        Token lv_timeTicks_10_0=null;
        Token lv_opaque_11_0=null;


        	enterRule();

        try {
            // InternalMyDsl.g:604:2: ( ( ( (lv_integer_0_0= 'INTEGER' ) ) | ( ( (lv_octetString_1_0= 'OCTET' ) ) otherlv_2= 'STRING' ) | ( ( (lv_objectIdentifier_3_0= 'OBJECT' ) ) otherlv_4= 'IDENTIFIER' ) | ( (lv_boolean_5_0= 'BOOLEAN' ) ) | ( (lv_null_6_0= 'NULL' ) ) | ( (lv_ipAddress_7_0= 'IpAddress' ) ) | ( (lv_counter32_8_0= 'Counter32' ) ) | ( (lv_gauge32_9_0= 'Gauge32' ) ) | ( (lv_timeTicks_10_0= 'TimeTicks' ) ) | ( (lv_opaque_11_0= 'Opaque' ) ) ) )
            // InternalMyDsl.g:605:2: ( ( (lv_integer_0_0= 'INTEGER' ) ) | ( ( (lv_octetString_1_0= 'OCTET' ) ) otherlv_2= 'STRING' ) | ( ( (lv_objectIdentifier_3_0= 'OBJECT' ) ) otherlv_4= 'IDENTIFIER' ) | ( (lv_boolean_5_0= 'BOOLEAN' ) ) | ( (lv_null_6_0= 'NULL' ) ) | ( (lv_ipAddress_7_0= 'IpAddress' ) ) | ( (lv_counter32_8_0= 'Counter32' ) ) | ( (lv_gauge32_9_0= 'Gauge32' ) ) | ( (lv_timeTicks_10_0= 'TimeTicks' ) ) | ( (lv_opaque_11_0= 'Opaque' ) ) )
            {
            // InternalMyDsl.g:605:2: ( ( (lv_integer_0_0= 'INTEGER' ) ) | ( ( (lv_octetString_1_0= 'OCTET' ) ) otherlv_2= 'STRING' ) | ( ( (lv_objectIdentifier_3_0= 'OBJECT' ) ) otherlv_4= 'IDENTIFIER' ) | ( (lv_boolean_5_0= 'BOOLEAN' ) ) | ( (lv_null_6_0= 'NULL' ) ) | ( (lv_ipAddress_7_0= 'IpAddress' ) ) | ( (lv_counter32_8_0= 'Counter32' ) ) | ( (lv_gauge32_9_0= 'Gauge32' ) ) | ( (lv_timeTicks_10_0= 'TimeTicks' ) ) | ( (lv_opaque_11_0= 'Opaque' ) ) )
            int alt7=10;
            switch ( input.LA(1) ) {
            case 22:
                {
                alt7=1;
                }
                break;
            case 23:
                {
                alt7=2;
                }
                break;
            case 25:
                {
                alt7=3;
                }
                break;
            case 27:
                {
                alt7=4;
                }
                break;
            case 28:
                {
                alt7=5;
                }
                break;
            case 29:
                {
                alt7=6;
                }
                break;
            case 30:
                {
                alt7=7;
                }
                break;
            case 31:
                {
                alt7=8;
                }
                break;
            case 32:
                {
                alt7=9;
                }
                break;
            case 33:
                {
                alt7=10;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 7, 0, input);

                throw nvae;
            }

            switch (alt7) {
                case 1 :
                    // InternalMyDsl.g:606:3: ( (lv_integer_0_0= 'INTEGER' ) )
                    {
                    // InternalMyDsl.g:606:3: ( (lv_integer_0_0= 'INTEGER' ) )
                    // InternalMyDsl.g:607:4: (lv_integer_0_0= 'INTEGER' )
                    {
                    // InternalMyDsl.g:607:4: (lv_integer_0_0= 'INTEGER' )
                    // InternalMyDsl.g:608:5: lv_integer_0_0= 'INTEGER'
                    {
                    lv_integer_0_0=(Token)match(input,22,FOLLOW_2); 

                    					newLeafNode(lv_integer_0_0, grammarAccess.getBuiltinTypeAccess().getIntegerINTEGERKeyword_0_0());
                    				

                    					if (current==null) {
                    						current = createModelElement(grammarAccess.getBuiltinTypeRule());
                    					}
                    					setWithLastConsumed(current, "integer", lv_integer_0_0 != null, "INTEGER");
                    				

                    }


                    }


                    }
                    break;
                case 2 :
                    // InternalMyDsl.g:621:3: ( ( (lv_octetString_1_0= 'OCTET' ) ) otherlv_2= 'STRING' )
                    {
                    // InternalMyDsl.g:621:3: ( ( (lv_octetString_1_0= 'OCTET' ) ) otherlv_2= 'STRING' )
                    // InternalMyDsl.g:622:4: ( (lv_octetString_1_0= 'OCTET' ) ) otherlv_2= 'STRING'
                    {
                    // InternalMyDsl.g:622:4: ( (lv_octetString_1_0= 'OCTET' ) )
                    // InternalMyDsl.g:623:5: (lv_octetString_1_0= 'OCTET' )
                    {
                    // InternalMyDsl.g:623:5: (lv_octetString_1_0= 'OCTET' )
                    // InternalMyDsl.g:624:6: lv_octetString_1_0= 'OCTET'
                    {
                    lv_octetString_1_0=(Token)match(input,23,FOLLOW_13); 

                    						newLeafNode(lv_octetString_1_0, grammarAccess.getBuiltinTypeAccess().getOctetStringOCTETKeyword_1_0_0());
                    					

                    						if (current==null) {
                    							current = createModelElement(grammarAccess.getBuiltinTypeRule());
                    						}
                    						setWithLastConsumed(current, "octetString", lv_octetString_1_0 != null, "OCTET");
                    					

                    }


                    }

                    otherlv_2=(Token)match(input,24,FOLLOW_2); 

                    				newLeafNode(otherlv_2, grammarAccess.getBuiltinTypeAccess().getSTRINGKeyword_1_1());
                    			

                    }


                    }
                    break;
                case 3 :
                    // InternalMyDsl.g:642:3: ( ( (lv_objectIdentifier_3_0= 'OBJECT' ) ) otherlv_4= 'IDENTIFIER' )
                    {
                    // InternalMyDsl.g:642:3: ( ( (lv_objectIdentifier_3_0= 'OBJECT' ) ) otherlv_4= 'IDENTIFIER' )
                    // InternalMyDsl.g:643:4: ( (lv_objectIdentifier_3_0= 'OBJECT' ) ) otherlv_4= 'IDENTIFIER'
                    {
                    // InternalMyDsl.g:643:4: ( (lv_objectIdentifier_3_0= 'OBJECT' ) )
                    // InternalMyDsl.g:644:5: (lv_objectIdentifier_3_0= 'OBJECT' )
                    {
                    // InternalMyDsl.g:644:5: (lv_objectIdentifier_3_0= 'OBJECT' )
                    // InternalMyDsl.g:645:6: lv_objectIdentifier_3_0= 'OBJECT'
                    {
                    lv_objectIdentifier_3_0=(Token)match(input,25,FOLLOW_14); 

                    						newLeafNode(lv_objectIdentifier_3_0, grammarAccess.getBuiltinTypeAccess().getObjectIdentifierOBJECTKeyword_2_0_0());
                    					

                    						if (current==null) {
                    							current = createModelElement(grammarAccess.getBuiltinTypeRule());
                    						}
                    						setWithLastConsumed(current, "objectIdentifier", lv_objectIdentifier_3_0 != null, "OBJECT");
                    					

                    }


                    }

                    otherlv_4=(Token)match(input,26,FOLLOW_2); 

                    				newLeafNode(otherlv_4, grammarAccess.getBuiltinTypeAccess().getIDENTIFIERKeyword_2_1());
                    			

                    }


                    }
                    break;
                case 4 :
                    // InternalMyDsl.g:663:3: ( (lv_boolean_5_0= 'BOOLEAN' ) )
                    {
                    // InternalMyDsl.g:663:3: ( (lv_boolean_5_0= 'BOOLEAN' ) )
                    // InternalMyDsl.g:664:4: (lv_boolean_5_0= 'BOOLEAN' )
                    {
                    // InternalMyDsl.g:664:4: (lv_boolean_5_0= 'BOOLEAN' )
                    // InternalMyDsl.g:665:5: lv_boolean_5_0= 'BOOLEAN'
                    {
                    lv_boolean_5_0=(Token)match(input,27,FOLLOW_2); 

                    					newLeafNode(lv_boolean_5_0, grammarAccess.getBuiltinTypeAccess().getBooleanBOOLEANKeyword_3_0());
                    				

                    					if (current==null) {
                    						current = createModelElement(grammarAccess.getBuiltinTypeRule());
                    					}
                    					setWithLastConsumed(current, "boolean", lv_boolean_5_0 != null, "BOOLEAN");
                    				

                    }


                    }


                    }
                    break;
                case 5 :
                    // InternalMyDsl.g:678:3: ( (lv_null_6_0= 'NULL' ) )
                    {
                    // InternalMyDsl.g:678:3: ( (lv_null_6_0= 'NULL' ) )
                    // InternalMyDsl.g:679:4: (lv_null_6_0= 'NULL' )
                    {
                    // InternalMyDsl.g:679:4: (lv_null_6_0= 'NULL' )
                    // InternalMyDsl.g:680:5: lv_null_6_0= 'NULL'
                    {
                    lv_null_6_0=(Token)match(input,28,FOLLOW_2); 

                    					newLeafNode(lv_null_6_0, grammarAccess.getBuiltinTypeAccess().getNullNULLKeyword_4_0());
                    				

                    					if (current==null) {
                    						current = createModelElement(grammarAccess.getBuiltinTypeRule());
                    					}
                    					setWithLastConsumed(current, "null", lv_null_6_0 != null, "NULL");
                    				

                    }


                    }


                    }
                    break;
                case 6 :
                    // InternalMyDsl.g:693:3: ( (lv_ipAddress_7_0= 'IpAddress' ) )
                    {
                    // InternalMyDsl.g:693:3: ( (lv_ipAddress_7_0= 'IpAddress' ) )
                    // InternalMyDsl.g:694:4: (lv_ipAddress_7_0= 'IpAddress' )
                    {
                    // InternalMyDsl.g:694:4: (lv_ipAddress_7_0= 'IpAddress' )
                    // InternalMyDsl.g:695:5: lv_ipAddress_7_0= 'IpAddress'
                    {
                    lv_ipAddress_7_0=(Token)match(input,29,FOLLOW_2); 

                    					newLeafNode(lv_ipAddress_7_0, grammarAccess.getBuiltinTypeAccess().getIpAddressIpAddressKeyword_5_0());
                    				

                    					if (current==null) {
                    						current = createModelElement(grammarAccess.getBuiltinTypeRule());
                    					}
                    					setWithLastConsumed(current, "ipAddress", lv_ipAddress_7_0 != null, "IpAddress");
                    				

                    }


                    }


                    }
                    break;
                case 7 :
                    // InternalMyDsl.g:708:3: ( (lv_counter32_8_0= 'Counter32' ) )
                    {
                    // InternalMyDsl.g:708:3: ( (lv_counter32_8_0= 'Counter32' ) )
                    // InternalMyDsl.g:709:4: (lv_counter32_8_0= 'Counter32' )
                    {
                    // InternalMyDsl.g:709:4: (lv_counter32_8_0= 'Counter32' )
                    // InternalMyDsl.g:710:5: lv_counter32_8_0= 'Counter32'
                    {
                    lv_counter32_8_0=(Token)match(input,30,FOLLOW_2); 

                    					newLeafNode(lv_counter32_8_0, grammarAccess.getBuiltinTypeAccess().getCounter32Counter32Keyword_6_0());
                    				

                    					if (current==null) {
                    						current = createModelElement(grammarAccess.getBuiltinTypeRule());
                    					}
                    					setWithLastConsumed(current, "counter32", lv_counter32_8_0 != null, "Counter32");
                    				

                    }


                    }


                    }
                    break;
                case 8 :
                    // InternalMyDsl.g:723:3: ( (lv_gauge32_9_0= 'Gauge32' ) )
                    {
                    // InternalMyDsl.g:723:3: ( (lv_gauge32_9_0= 'Gauge32' ) )
                    // InternalMyDsl.g:724:4: (lv_gauge32_9_0= 'Gauge32' )
                    {
                    // InternalMyDsl.g:724:4: (lv_gauge32_9_0= 'Gauge32' )
                    // InternalMyDsl.g:725:5: lv_gauge32_9_0= 'Gauge32'
                    {
                    lv_gauge32_9_0=(Token)match(input,31,FOLLOW_2); 

                    					newLeafNode(lv_gauge32_9_0, grammarAccess.getBuiltinTypeAccess().getGauge32Gauge32Keyword_7_0());
                    				

                    					if (current==null) {
                    						current = createModelElement(grammarAccess.getBuiltinTypeRule());
                    					}
                    					setWithLastConsumed(current, "gauge32", lv_gauge32_9_0 != null, "Gauge32");
                    				

                    }


                    }


                    }
                    break;
                case 9 :
                    // InternalMyDsl.g:738:3: ( (lv_timeTicks_10_0= 'TimeTicks' ) )
                    {
                    // InternalMyDsl.g:738:3: ( (lv_timeTicks_10_0= 'TimeTicks' ) )
                    // InternalMyDsl.g:739:4: (lv_timeTicks_10_0= 'TimeTicks' )
                    {
                    // InternalMyDsl.g:739:4: (lv_timeTicks_10_0= 'TimeTicks' )
                    // InternalMyDsl.g:740:5: lv_timeTicks_10_0= 'TimeTicks'
                    {
                    lv_timeTicks_10_0=(Token)match(input,32,FOLLOW_2); 

                    					newLeafNode(lv_timeTicks_10_0, grammarAccess.getBuiltinTypeAccess().getTimeTicksTimeTicksKeyword_8_0());
                    				

                    					if (current==null) {
                    						current = createModelElement(grammarAccess.getBuiltinTypeRule());
                    					}
                    					setWithLastConsumed(current, "timeTicks", lv_timeTicks_10_0 != null, "TimeTicks");
                    				

                    }


                    }


                    }
                    break;
                case 10 :
                    // InternalMyDsl.g:753:3: ( (lv_opaque_11_0= 'Opaque' ) )
                    {
                    // InternalMyDsl.g:753:3: ( (lv_opaque_11_0= 'Opaque' ) )
                    // InternalMyDsl.g:754:4: (lv_opaque_11_0= 'Opaque' )
                    {
                    // InternalMyDsl.g:754:4: (lv_opaque_11_0= 'Opaque' )
                    // InternalMyDsl.g:755:5: lv_opaque_11_0= 'Opaque'
                    {
                    lv_opaque_11_0=(Token)match(input,33,FOLLOW_2); 

                    					newLeafNode(lv_opaque_11_0, grammarAccess.getBuiltinTypeAccess().getOpaqueOpaqueKeyword_9_0());
                    				

                    					if (current==null) {
                    						current = createModelElement(grammarAccess.getBuiltinTypeRule());
                    					}
                    					setWithLastConsumed(current, "opaque", lv_opaque_11_0 != null, "Opaque");
                    				

                    }


                    }


                    }
                    break;

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleBuiltinType"


    // $ANTLR start "entryRuleDefinedType"
    // InternalMyDsl.g:771:1: entryRuleDefinedType returns [EObject current=null] : iv_ruleDefinedType= ruleDefinedType EOF ;
    public final EObject entryRuleDefinedType() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleDefinedType = null;


        try {
            // InternalMyDsl.g:771:52: (iv_ruleDefinedType= ruleDefinedType EOF )
            // InternalMyDsl.g:772:2: iv_ruleDefinedType= ruleDefinedType EOF
            {
             newCompositeNode(grammarAccess.getDefinedTypeRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleDefinedType=ruleDefinedType();

            state._fsp--;

             current =iv_ruleDefinedType; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleDefinedType"


    // $ANTLR start "ruleDefinedType"
    // InternalMyDsl.g:778:1: ruleDefinedType returns [EObject current=null] : ( (otherlv_0= RULE_IDENTIFIER ) ) ;
    public final EObject ruleDefinedType() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;


        	enterRule();

        try {
            // InternalMyDsl.g:784:2: ( ( (otherlv_0= RULE_IDENTIFIER ) ) )
            // InternalMyDsl.g:785:2: ( (otherlv_0= RULE_IDENTIFIER ) )
            {
            // InternalMyDsl.g:785:2: ( (otherlv_0= RULE_IDENTIFIER ) )
            // InternalMyDsl.g:786:3: (otherlv_0= RULE_IDENTIFIER )
            {
            // InternalMyDsl.g:786:3: (otherlv_0= RULE_IDENTIFIER )
            // InternalMyDsl.g:787:4: otherlv_0= RULE_IDENTIFIER
            {

            				if (current==null) {
            					current = createModelElement(grammarAccess.getDefinedTypeRule());
            				}
            			
            otherlv_0=(Token)match(input,RULE_IDENTIFIER,FOLLOW_2); 

            				newLeafNode(otherlv_0, grammarAccess.getDefinedTypeAccess().getNameTypeDefinitionCrossReference_0());
            			

            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleDefinedType"


    // $ANTLR start "entryRuleSequenceType"
    // InternalMyDsl.g:801:1: entryRuleSequenceType returns [EObject current=null] : iv_ruleSequenceType= ruleSequenceType EOF ;
    public final EObject entryRuleSequenceType() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleSequenceType = null;


        try {
            // InternalMyDsl.g:801:53: (iv_ruleSequenceType= ruleSequenceType EOF )
            // InternalMyDsl.g:802:2: iv_ruleSequenceType= ruleSequenceType EOF
            {
             newCompositeNode(grammarAccess.getSequenceTypeRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleSequenceType=ruleSequenceType();

            state._fsp--;

             current =iv_ruleSequenceType; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleSequenceType"


    // $ANTLR start "ruleSequenceType"
    // InternalMyDsl.g:808:1: ruleSequenceType returns [EObject current=null] : (otherlv_0= 'SEQUENCE' otherlv_1= '{' ( (lv_components_2_0= ruleNamedType ) ) (otherlv_3= ',' ( (lv_components_4_0= ruleNamedType ) ) )* otherlv_5= '}' ) ;
    public final EObject ruleSequenceType() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_1=null;
        Token otherlv_3=null;
        Token otherlv_5=null;
        EObject lv_components_2_0 = null;

        EObject lv_components_4_0 = null;



        	enterRule();

        try {
            // InternalMyDsl.g:814:2: ( (otherlv_0= 'SEQUENCE' otherlv_1= '{' ( (lv_components_2_0= ruleNamedType ) ) (otherlv_3= ',' ( (lv_components_4_0= ruleNamedType ) ) )* otherlv_5= '}' ) )
            // InternalMyDsl.g:815:2: (otherlv_0= 'SEQUENCE' otherlv_1= '{' ( (lv_components_2_0= ruleNamedType ) ) (otherlv_3= ',' ( (lv_components_4_0= ruleNamedType ) ) )* otherlv_5= '}' )
            {
            // InternalMyDsl.g:815:2: (otherlv_0= 'SEQUENCE' otherlv_1= '{' ( (lv_components_2_0= ruleNamedType ) ) (otherlv_3= ',' ( (lv_components_4_0= ruleNamedType ) ) )* otherlv_5= '}' )
            // InternalMyDsl.g:816:3: otherlv_0= 'SEQUENCE' otherlv_1= '{' ( (lv_components_2_0= ruleNamedType ) ) (otherlv_3= ',' ( (lv_components_4_0= ruleNamedType ) ) )* otherlv_5= '}'
            {
            otherlv_0=(Token)match(input,34,FOLLOW_4); 

            			newLeafNode(otherlv_0, grammarAccess.getSequenceTypeAccess().getSEQUENCEKeyword_0());
            		
            otherlv_1=(Token)match(input,13,FOLLOW_10); 

            			newLeafNode(otherlv_1, grammarAccess.getSequenceTypeAccess().getLeftCurlyBracketKeyword_1());
            		
            // InternalMyDsl.g:824:3: ( (lv_components_2_0= ruleNamedType ) )
            // InternalMyDsl.g:825:4: (lv_components_2_0= ruleNamedType )
            {
            // InternalMyDsl.g:825:4: (lv_components_2_0= ruleNamedType )
            // InternalMyDsl.g:826:5: lv_components_2_0= ruleNamedType
            {

            					newCompositeNode(grammarAccess.getSequenceTypeAccess().getComponentsNamedTypeParserRuleCall_2_0());
            				
            pushFollow(FOLLOW_15);
            lv_components_2_0=ruleNamedType();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getSequenceTypeRule());
            					}
            					add(
            						current,
            						"components",
            						lv_components_2_0,
            						"org.xtext.example.mydsl.MyDsl.NamedType");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            // InternalMyDsl.g:843:3: (otherlv_3= ',' ( (lv_components_4_0= ruleNamedType ) ) )*
            loop8:
            do {
                int alt8=2;
                int LA8_0 = input.LA(1);

                if ( (LA8_0==20) ) {
                    alt8=1;
                }


                switch (alt8) {
            	case 1 :
            	    // InternalMyDsl.g:844:4: otherlv_3= ',' ( (lv_components_4_0= ruleNamedType ) )
            	    {
            	    otherlv_3=(Token)match(input,20,FOLLOW_10); 

            	    				newLeafNode(otherlv_3, grammarAccess.getSequenceTypeAccess().getCommaKeyword_3_0());
            	    			
            	    // InternalMyDsl.g:848:4: ( (lv_components_4_0= ruleNamedType ) )
            	    // InternalMyDsl.g:849:5: (lv_components_4_0= ruleNamedType )
            	    {
            	    // InternalMyDsl.g:849:5: (lv_components_4_0= ruleNamedType )
            	    // InternalMyDsl.g:850:6: lv_components_4_0= ruleNamedType
            	    {

            	    						newCompositeNode(grammarAccess.getSequenceTypeAccess().getComponentsNamedTypeParserRuleCall_3_1_0());
            	    					
            	    pushFollow(FOLLOW_15);
            	    lv_components_4_0=ruleNamedType();

            	    state._fsp--;


            	    						if (current==null) {
            	    							current = createModelElementForParent(grammarAccess.getSequenceTypeRule());
            	    						}
            	    						add(
            	    							current,
            	    							"components",
            	    							lv_components_4_0,
            	    							"org.xtext.example.mydsl.MyDsl.NamedType");
            	    						afterParserOrEnumRuleCall();
            	    					

            	    }


            	    }


            	    }
            	    break;

            	default :
            	    break loop8;
                }
            } while (true);

            otherlv_5=(Token)match(input,14,FOLLOW_2); 

            			newLeafNode(otherlv_5, grammarAccess.getSequenceTypeAccess().getRightCurlyBracketKeyword_4());
            		

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleSequenceType"


    // $ANTLR start "entryRuleSequenceOfType"
    // InternalMyDsl.g:876:1: entryRuleSequenceOfType returns [EObject current=null] : iv_ruleSequenceOfType= ruleSequenceOfType EOF ;
    public final EObject entryRuleSequenceOfType() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleSequenceOfType = null;


        try {
            // InternalMyDsl.g:876:55: (iv_ruleSequenceOfType= ruleSequenceOfType EOF )
            // InternalMyDsl.g:877:2: iv_ruleSequenceOfType= ruleSequenceOfType EOF
            {
             newCompositeNode(grammarAccess.getSequenceOfTypeRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleSequenceOfType=ruleSequenceOfType();

            state._fsp--;

             current =iv_ruleSequenceOfType; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleSequenceOfType"


    // $ANTLR start "ruleSequenceOfType"
    // InternalMyDsl.g:883:1: ruleSequenceOfType returns [EObject current=null] : (otherlv_0= 'SEQUENCE' otherlv_1= 'OF' ( (lv_elementType_2_0= ruleType ) ) ) ;
    public final EObject ruleSequenceOfType() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_1=null;
        EObject lv_elementType_2_0 = null;



        	enterRule();

        try {
            // InternalMyDsl.g:889:2: ( (otherlv_0= 'SEQUENCE' otherlv_1= 'OF' ( (lv_elementType_2_0= ruleType ) ) ) )
            // InternalMyDsl.g:890:2: (otherlv_0= 'SEQUENCE' otherlv_1= 'OF' ( (lv_elementType_2_0= ruleType ) ) )
            {
            // InternalMyDsl.g:890:2: (otherlv_0= 'SEQUENCE' otherlv_1= 'OF' ( (lv_elementType_2_0= ruleType ) ) )
            // InternalMyDsl.g:891:3: otherlv_0= 'SEQUENCE' otherlv_1= 'OF' ( (lv_elementType_2_0= ruleType ) )
            {
            otherlv_0=(Token)match(input,34,FOLLOW_16); 

            			newLeafNode(otherlv_0, grammarAccess.getSequenceOfTypeAccess().getSEQUENCEKeyword_0());
            		
            otherlv_1=(Token)match(input,35,FOLLOW_12); 

            			newLeafNode(otherlv_1, grammarAccess.getSequenceOfTypeAccess().getOFKeyword_1());
            		
            // InternalMyDsl.g:899:3: ( (lv_elementType_2_0= ruleType ) )
            // InternalMyDsl.g:900:4: (lv_elementType_2_0= ruleType )
            {
            // InternalMyDsl.g:900:4: (lv_elementType_2_0= ruleType )
            // InternalMyDsl.g:901:5: lv_elementType_2_0= ruleType
            {

            					newCompositeNode(grammarAccess.getSequenceOfTypeAccess().getElementTypeTypeParserRuleCall_2_0());
            				
            pushFollow(FOLLOW_2);
            lv_elementType_2_0=ruleType();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getSequenceOfTypeRule());
            					}
            					set(
            						current,
            						"elementType",
            						lv_elementType_2_0,
            						"org.xtext.example.mydsl.MyDsl.Type");
            					afterParserOrEnumRuleCall();
            				

            }


            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleSequenceOfType"


    // $ANTLR start "entryRuleChoiceType"
    // InternalMyDsl.g:922:1: entryRuleChoiceType returns [EObject current=null] : iv_ruleChoiceType= ruleChoiceType EOF ;
    public final EObject entryRuleChoiceType() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleChoiceType = null;


        try {
            // InternalMyDsl.g:922:51: (iv_ruleChoiceType= ruleChoiceType EOF )
            // InternalMyDsl.g:923:2: iv_ruleChoiceType= ruleChoiceType EOF
            {
             newCompositeNode(grammarAccess.getChoiceTypeRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleChoiceType=ruleChoiceType();

            state._fsp--;

             current =iv_ruleChoiceType; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleChoiceType"


    // $ANTLR start "ruleChoiceType"
    // InternalMyDsl.g:929:1: ruleChoiceType returns [EObject current=null] : (otherlv_0= 'CHOICE' otherlv_1= '{' ( (lv_alternatives_2_0= ruleNamedType ) ) (otherlv_3= ',' ( (lv_alternatives_4_0= ruleNamedType ) ) )* otherlv_5= '}' ) ;
    public final EObject ruleChoiceType() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_1=null;
        Token otherlv_3=null;
        Token otherlv_5=null;
        EObject lv_alternatives_2_0 = null;

        EObject lv_alternatives_4_0 = null;



        	enterRule();

        try {
            // InternalMyDsl.g:935:2: ( (otherlv_0= 'CHOICE' otherlv_1= '{' ( (lv_alternatives_2_0= ruleNamedType ) ) (otherlv_3= ',' ( (lv_alternatives_4_0= ruleNamedType ) ) )* otherlv_5= '}' ) )
            // InternalMyDsl.g:936:2: (otherlv_0= 'CHOICE' otherlv_1= '{' ( (lv_alternatives_2_0= ruleNamedType ) ) (otherlv_3= ',' ( (lv_alternatives_4_0= ruleNamedType ) ) )* otherlv_5= '}' )
            {
            // InternalMyDsl.g:936:2: (otherlv_0= 'CHOICE' otherlv_1= '{' ( (lv_alternatives_2_0= ruleNamedType ) ) (otherlv_3= ',' ( (lv_alternatives_4_0= ruleNamedType ) ) )* otherlv_5= '}' )
            // InternalMyDsl.g:937:3: otherlv_0= 'CHOICE' otherlv_1= '{' ( (lv_alternatives_2_0= ruleNamedType ) ) (otherlv_3= ',' ( (lv_alternatives_4_0= ruleNamedType ) ) )* otherlv_5= '}'
            {
            otherlv_0=(Token)match(input,36,FOLLOW_4); 

            			newLeafNode(otherlv_0, grammarAccess.getChoiceTypeAccess().getCHOICEKeyword_0());
            		
            otherlv_1=(Token)match(input,13,FOLLOW_10); 

            			newLeafNode(otherlv_1, grammarAccess.getChoiceTypeAccess().getLeftCurlyBracketKeyword_1());
            		
            // InternalMyDsl.g:945:3: ( (lv_alternatives_2_0= ruleNamedType ) )
            // InternalMyDsl.g:946:4: (lv_alternatives_2_0= ruleNamedType )
            {
            // InternalMyDsl.g:946:4: (lv_alternatives_2_0= ruleNamedType )
            // InternalMyDsl.g:947:5: lv_alternatives_2_0= ruleNamedType
            {

            					newCompositeNode(grammarAccess.getChoiceTypeAccess().getAlternativesNamedTypeParserRuleCall_2_0());
            				
            pushFollow(FOLLOW_15);
            lv_alternatives_2_0=ruleNamedType();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getChoiceTypeRule());
            					}
            					add(
            						current,
            						"alternatives",
            						lv_alternatives_2_0,
            						"org.xtext.example.mydsl.MyDsl.NamedType");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            // InternalMyDsl.g:964:3: (otherlv_3= ',' ( (lv_alternatives_4_0= ruleNamedType ) ) )*
            loop9:
            do {
                int alt9=2;
                int LA9_0 = input.LA(1);

                if ( (LA9_0==20) ) {
                    alt9=1;
                }


                switch (alt9) {
            	case 1 :
            	    // InternalMyDsl.g:965:4: otherlv_3= ',' ( (lv_alternatives_4_0= ruleNamedType ) )
            	    {
            	    otherlv_3=(Token)match(input,20,FOLLOW_10); 

            	    				newLeafNode(otherlv_3, grammarAccess.getChoiceTypeAccess().getCommaKeyword_3_0());
            	    			
            	    // InternalMyDsl.g:969:4: ( (lv_alternatives_4_0= ruleNamedType ) )
            	    // InternalMyDsl.g:970:5: (lv_alternatives_4_0= ruleNamedType )
            	    {
            	    // InternalMyDsl.g:970:5: (lv_alternatives_4_0= ruleNamedType )
            	    // InternalMyDsl.g:971:6: lv_alternatives_4_0= ruleNamedType
            	    {

            	    						newCompositeNode(grammarAccess.getChoiceTypeAccess().getAlternativesNamedTypeParserRuleCall_3_1_0());
            	    					
            	    pushFollow(FOLLOW_15);
            	    lv_alternatives_4_0=ruleNamedType();

            	    state._fsp--;


            	    						if (current==null) {
            	    							current = createModelElementForParent(grammarAccess.getChoiceTypeRule());
            	    						}
            	    						add(
            	    							current,
            	    							"alternatives",
            	    							lv_alternatives_4_0,
            	    							"org.xtext.example.mydsl.MyDsl.NamedType");
            	    						afterParserOrEnumRuleCall();
            	    					

            	    }


            	    }


            	    }
            	    break;

            	default :
            	    break loop9;
                }
            } while (true);

            otherlv_5=(Token)match(input,14,FOLLOW_2); 

            			newLeafNode(otherlv_5, grammarAccess.getChoiceTypeAccess().getRightCurlyBracketKeyword_4());
            		

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleChoiceType"


    // $ANTLR start "entryRuleNamedType"
    // InternalMyDsl.g:997:1: entryRuleNamedType returns [EObject current=null] : iv_ruleNamedType= ruleNamedType EOF ;
    public final EObject entryRuleNamedType() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleNamedType = null;


        try {
            // InternalMyDsl.g:997:50: (iv_ruleNamedType= ruleNamedType EOF )
            // InternalMyDsl.g:998:2: iv_ruleNamedType= ruleNamedType EOF
            {
             newCompositeNode(grammarAccess.getNamedTypeRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleNamedType=ruleNamedType();

            state._fsp--;

             current =iv_ruleNamedType; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleNamedType"


    // $ANTLR start "ruleNamedType"
    // InternalMyDsl.g:1004:1: ruleNamedType returns [EObject current=null] : ( ( (lv_name_0_0= RULE_IDENTIFIER ) ) ( (lv_type_1_0= ruleType ) ) ) ;
    public final EObject ruleNamedType() throws RecognitionException {
        EObject current = null;

        Token lv_name_0_0=null;
        EObject lv_type_1_0 = null;



        	enterRule();

        try {
            // InternalMyDsl.g:1010:2: ( ( ( (lv_name_0_0= RULE_IDENTIFIER ) ) ( (lv_type_1_0= ruleType ) ) ) )
            // InternalMyDsl.g:1011:2: ( ( (lv_name_0_0= RULE_IDENTIFIER ) ) ( (lv_type_1_0= ruleType ) ) )
            {
            // InternalMyDsl.g:1011:2: ( ( (lv_name_0_0= RULE_IDENTIFIER ) ) ( (lv_type_1_0= ruleType ) ) )
            // InternalMyDsl.g:1012:3: ( (lv_name_0_0= RULE_IDENTIFIER ) ) ( (lv_type_1_0= ruleType ) )
            {
            // InternalMyDsl.g:1012:3: ( (lv_name_0_0= RULE_IDENTIFIER ) )
            // InternalMyDsl.g:1013:4: (lv_name_0_0= RULE_IDENTIFIER )
            {
            // InternalMyDsl.g:1013:4: (lv_name_0_0= RULE_IDENTIFIER )
            // InternalMyDsl.g:1014:5: lv_name_0_0= RULE_IDENTIFIER
            {
            lv_name_0_0=(Token)match(input,RULE_IDENTIFIER,FOLLOW_12); 

            					newLeafNode(lv_name_0_0, grammarAccess.getNamedTypeAccess().getNameIDENTIFIERTerminalRuleCall_0_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getNamedTypeRule());
            					}
            					setWithLastConsumed(
            						current,
            						"name",
            						lv_name_0_0,
            						"org.xtext.example.mydsl.MyDsl.IDENTIFIER");
            				

            }


            }

            // InternalMyDsl.g:1030:3: ( (lv_type_1_0= ruleType ) )
            // InternalMyDsl.g:1031:4: (lv_type_1_0= ruleType )
            {
            // InternalMyDsl.g:1031:4: (lv_type_1_0= ruleType )
            // InternalMyDsl.g:1032:5: lv_type_1_0= ruleType
            {

            					newCompositeNode(grammarAccess.getNamedTypeAccess().getTypeTypeParserRuleCall_1_0());
            				
            pushFollow(FOLLOW_2);
            lv_type_1_0=ruleType();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getNamedTypeRule());
            					}
            					set(
            						current,
            						"type",
            						lv_type_1_0,
            						"org.xtext.example.mydsl.MyDsl.Type");
            					afterParserOrEnumRuleCall();
            				

            }


            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleNamedType"


    // $ANTLR start "entryRuleValueDefinition"
    // InternalMyDsl.g:1053:1: entryRuleValueDefinition returns [EObject current=null] : iv_ruleValueDefinition= ruleValueDefinition EOF ;
    public final EObject entryRuleValueDefinition() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleValueDefinition = null;


        try {
            // InternalMyDsl.g:1053:56: (iv_ruleValueDefinition= ruleValueDefinition EOF )
            // InternalMyDsl.g:1054:2: iv_ruleValueDefinition= ruleValueDefinition EOF
            {
             newCompositeNode(grammarAccess.getValueDefinitionRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleValueDefinition=ruleValueDefinition();

            state._fsp--;

             current =iv_ruleValueDefinition; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleValueDefinition"


    // $ANTLR start "ruleValueDefinition"
    // InternalMyDsl.g:1060:1: ruleValueDefinition returns [EObject current=null] : ( ( (lv_name_0_0= RULE_IDENTIFIER ) ) otherlv_1= '::=' ( (lv_value_2_0= ruleValue ) ) ) ;
    public final EObject ruleValueDefinition() throws RecognitionException {
        EObject current = null;

        Token lv_name_0_0=null;
        Token otherlv_1=null;
        EObject lv_value_2_0 = null;



        	enterRule();

        try {
            // InternalMyDsl.g:1066:2: ( ( ( (lv_name_0_0= RULE_IDENTIFIER ) ) otherlv_1= '::=' ( (lv_value_2_0= ruleValue ) ) ) )
            // InternalMyDsl.g:1067:2: ( ( (lv_name_0_0= RULE_IDENTIFIER ) ) otherlv_1= '::=' ( (lv_value_2_0= ruleValue ) ) )
            {
            // InternalMyDsl.g:1067:2: ( ( (lv_name_0_0= RULE_IDENTIFIER ) ) otherlv_1= '::=' ( (lv_value_2_0= ruleValue ) ) )
            // InternalMyDsl.g:1068:3: ( (lv_name_0_0= RULE_IDENTIFIER ) ) otherlv_1= '::=' ( (lv_value_2_0= ruleValue ) )
            {
            // InternalMyDsl.g:1068:3: ( (lv_name_0_0= RULE_IDENTIFIER ) )
            // InternalMyDsl.g:1069:4: (lv_name_0_0= RULE_IDENTIFIER )
            {
            // InternalMyDsl.g:1069:4: (lv_name_0_0= RULE_IDENTIFIER )
            // InternalMyDsl.g:1070:5: lv_name_0_0= RULE_IDENTIFIER
            {
            lv_name_0_0=(Token)match(input,RULE_IDENTIFIER,FOLLOW_7); 

            					newLeafNode(lv_name_0_0, grammarAccess.getValueDefinitionAccess().getNameIDENTIFIERTerminalRuleCall_0_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getValueDefinitionRule());
            					}
            					setWithLastConsumed(
            						current,
            						"name",
            						lv_name_0_0,
            						"org.xtext.example.mydsl.MyDsl.IDENTIFIER");
            				

            }


            }

            otherlv_1=(Token)match(input,16,FOLLOW_17); 

            			newLeafNode(otherlv_1, grammarAccess.getValueDefinitionAccess().getColonColonEqualsSignKeyword_1());
            		
            // InternalMyDsl.g:1090:3: ( (lv_value_2_0= ruleValue ) )
            // InternalMyDsl.g:1091:4: (lv_value_2_0= ruleValue )
            {
            // InternalMyDsl.g:1091:4: (lv_value_2_0= ruleValue )
            // InternalMyDsl.g:1092:5: lv_value_2_0= ruleValue
            {

            					newCompositeNode(grammarAccess.getValueDefinitionAccess().getValueValueParserRuleCall_2_0());
            				
            pushFollow(FOLLOW_2);
            lv_value_2_0=ruleValue();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getValueDefinitionRule());
            					}
            					set(
            						current,
            						"value",
            						lv_value_2_0,
            						"org.xtext.example.mydsl.MyDsl.Value");
            					afterParserOrEnumRuleCall();
            				

            }


            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleValueDefinition"


    // $ANTLR start "entryRuleValue"
    // InternalMyDsl.g:1113:1: entryRuleValue returns [EObject current=null] : iv_ruleValue= ruleValue EOF ;
    public final EObject entryRuleValue() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleValue = null;


        try {
            // InternalMyDsl.g:1113:46: (iv_ruleValue= ruleValue EOF )
            // InternalMyDsl.g:1114:2: iv_ruleValue= ruleValue EOF
            {
             newCompositeNode(grammarAccess.getValueRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleValue=ruleValue();

            state._fsp--;

             current =iv_ruleValue; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleValue"


    // $ANTLR start "ruleValue"
    // InternalMyDsl.g:1120:1: ruleValue returns [EObject current=null] : ( ( (lv_objectIdentifier_0_0= ruleObjectIdentifierValue ) ) | ( (lv_integer_1_0= ruleIntegerValue ) ) ) ;
    public final EObject ruleValue() throws RecognitionException {
        EObject current = null;

        EObject lv_objectIdentifier_0_0 = null;

        EObject lv_integer_1_0 = null;



        	enterRule();

        try {
            // InternalMyDsl.g:1126:2: ( ( ( (lv_objectIdentifier_0_0= ruleObjectIdentifierValue ) ) | ( (lv_integer_1_0= ruleIntegerValue ) ) ) )
            // InternalMyDsl.g:1127:2: ( ( (lv_objectIdentifier_0_0= ruleObjectIdentifierValue ) ) | ( (lv_integer_1_0= ruleIntegerValue ) ) )
            {
            // InternalMyDsl.g:1127:2: ( ( (lv_objectIdentifier_0_0= ruleObjectIdentifierValue ) ) | ( (lv_integer_1_0= ruleIntegerValue ) ) )
            int alt10=2;
            int LA10_0 = input.LA(1);

            if ( (LA10_0==13) ) {
                alt10=1;
            }
            else if ( (LA10_0==RULE_INT) ) {
                alt10=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 10, 0, input);

                throw nvae;
            }
            switch (alt10) {
                case 1 :
                    // InternalMyDsl.g:1128:3: ( (lv_objectIdentifier_0_0= ruleObjectIdentifierValue ) )
                    {
                    // InternalMyDsl.g:1128:3: ( (lv_objectIdentifier_0_0= ruleObjectIdentifierValue ) )
                    // InternalMyDsl.g:1129:4: (lv_objectIdentifier_0_0= ruleObjectIdentifierValue )
                    {
                    // InternalMyDsl.g:1129:4: (lv_objectIdentifier_0_0= ruleObjectIdentifierValue )
                    // InternalMyDsl.g:1130:5: lv_objectIdentifier_0_0= ruleObjectIdentifierValue
                    {

                    					newCompositeNode(grammarAccess.getValueAccess().getObjectIdentifierObjectIdentifierValueParserRuleCall_0_0());
                    				
                    pushFollow(FOLLOW_2);
                    lv_objectIdentifier_0_0=ruleObjectIdentifierValue();

                    state._fsp--;


                    					if (current==null) {
                    						current = createModelElementForParent(grammarAccess.getValueRule());
                    					}
                    					set(
                    						current,
                    						"objectIdentifier",
                    						lv_objectIdentifier_0_0,
                    						"org.xtext.example.mydsl.MyDsl.ObjectIdentifierValue");
                    					afterParserOrEnumRuleCall();
                    				

                    }


                    }


                    }
                    break;
                case 2 :
                    // InternalMyDsl.g:1148:3: ( (lv_integer_1_0= ruleIntegerValue ) )
                    {
                    // InternalMyDsl.g:1148:3: ( (lv_integer_1_0= ruleIntegerValue ) )
                    // InternalMyDsl.g:1149:4: (lv_integer_1_0= ruleIntegerValue )
                    {
                    // InternalMyDsl.g:1149:4: (lv_integer_1_0= ruleIntegerValue )
                    // InternalMyDsl.g:1150:5: lv_integer_1_0= ruleIntegerValue
                    {

                    					newCompositeNode(grammarAccess.getValueAccess().getIntegerIntegerValueParserRuleCall_1_0());
                    				
                    pushFollow(FOLLOW_2);
                    lv_integer_1_0=ruleIntegerValue();

                    state._fsp--;


                    					if (current==null) {
                    						current = createModelElementForParent(grammarAccess.getValueRule());
                    					}
                    					set(
                    						current,
                    						"integer",
                    						lv_integer_1_0,
                    						"org.xtext.example.mydsl.MyDsl.IntegerValue");
                    					afterParserOrEnumRuleCall();
                    				

                    }


                    }


                    }
                    break;

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleValue"


    // $ANTLR start "entryRuleIntegerValue"
    // InternalMyDsl.g:1171:1: entryRuleIntegerValue returns [EObject current=null] : iv_ruleIntegerValue= ruleIntegerValue EOF ;
    public final EObject entryRuleIntegerValue() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleIntegerValue = null;


        try {
            // InternalMyDsl.g:1171:53: (iv_ruleIntegerValue= ruleIntegerValue EOF )
            // InternalMyDsl.g:1172:2: iv_ruleIntegerValue= ruleIntegerValue EOF
            {
             newCompositeNode(grammarAccess.getIntegerValueRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleIntegerValue=ruleIntegerValue();

            state._fsp--;

             current =iv_ruleIntegerValue; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleIntegerValue"


    // $ANTLR start "ruleIntegerValue"
    // InternalMyDsl.g:1178:1: ruleIntegerValue returns [EObject current=null] : ( (lv_value_0_0= RULE_INT ) ) ;
    public final EObject ruleIntegerValue() throws RecognitionException {
        EObject current = null;

        Token lv_value_0_0=null;


        	enterRule();

        try {
            // InternalMyDsl.g:1184:2: ( ( (lv_value_0_0= RULE_INT ) ) )
            // InternalMyDsl.g:1185:2: ( (lv_value_0_0= RULE_INT ) )
            {
            // InternalMyDsl.g:1185:2: ( (lv_value_0_0= RULE_INT ) )
            // InternalMyDsl.g:1186:3: (lv_value_0_0= RULE_INT )
            {
            // InternalMyDsl.g:1186:3: (lv_value_0_0= RULE_INT )
            // InternalMyDsl.g:1187:4: lv_value_0_0= RULE_INT
            {
            lv_value_0_0=(Token)match(input,RULE_INT,FOLLOW_2); 

            				newLeafNode(lv_value_0_0, grammarAccess.getIntegerValueAccess().getValueINTTerminalRuleCall_0());
            			

            				if (current==null) {
            					current = createModelElement(grammarAccess.getIntegerValueRule());
            				}
            				setWithLastConsumed(
            					current,
            					"value",
            					lv_value_0_0,
            					"org.eclipse.xtext.common.Terminals.INT");
            			

            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleIntegerValue"


    // $ANTLR start "entryRuleObjectIdentifierValue"
    // InternalMyDsl.g:1206:1: entryRuleObjectIdentifierValue returns [EObject current=null] : iv_ruleObjectIdentifierValue= ruleObjectIdentifierValue EOF ;
    public final EObject entryRuleObjectIdentifierValue() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleObjectIdentifierValue = null;


        try {
            // InternalMyDsl.g:1206:62: (iv_ruleObjectIdentifierValue= ruleObjectIdentifierValue EOF )
            // InternalMyDsl.g:1207:2: iv_ruleObjectIdentifierValue= ruleObjectIdentifierValue EOF
            {
             newCompositeNode(grammarAccess.getObjectIdentifierValueRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleObjectIdentifierValue=ruleObjectIdentifierValue();

            state._fsp--;

             current =iv_ruleObjectIdentifierValue; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleObjectIdentifierValue"


    // $ANTLR start "ruleObjectIdentifierValue"
    // InternalMyDsl.g:1213:1: ruleObjectIdentifierValue returns [EObject current=null] : (otherlv_0= '{' ( (lv_components_1_0= ruleOidComponent ) )+ otherlv_2= '}' ) ;
    public final EObject ruleObjectIdentifierValue() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_2=null;
        EObject lv_components_1_0 = null;



        	enterRule();

        try {
            // InternalMyDsl.g:1219:2: ( (otherlv_0= '{' ( (lv_components_1_0= ruleOidComponent ) )+ otherlv_2= '}' ) )
            // InternalMyDsl.g:1220:2: (otherlv_0= '{' ( (lv_components_1_0= ruleOidComponent ) )+ otherlv_2= '}' )
            {
            // InternalMyDsl.g:1220:2: (otherlv_0= '{' ( (lv_components_1_0= ruleOidComponent ) )+ otherlv_2= '}' )
            // InternalMyDsl.g:1221:3: otherlv_0= '{' ( (lv_components_1_0= ruleOidComponent ) )+ otherlv_2= '}'
            {
            otherlv_0=(Token)match(input,13,FOLLOW_18); 

            			newLeafNode(otherlv_0, grammarAccess.getObjectIdentifierValueAccess().getLeftCurlyBracketKeyword_0());
            		
            // InternalMyDsl.g:1225:3: ( (lv_components_1_0= ruleOidComponent ) )+
            int cnt11=0;
            loop11:
            do {
                int alt11=2;
                int LA11_0 = input.LA(1);

                if ( ((LA11_0>=RULE_IDENTIFIER && LA11_0<=RULE_INT)) ) {
                    alt11=1;
                }


                switch (alt11) {
            	case 1 :
            	    // InternalMyDsl.g:1226:4: (lv_components_1_0= ruleOidComponent )
            	    {
            	    // InternalMyDsl.g:1226:4: (lv_components_1_0= ruleOidComponent )
            	    // InternalMyDsl.g:1227:5: lv_components_1_0= ruleOidComponent
            	    {

            	    					newCompositeNode(grammarAccess.getObjectIdentifierValueAccess().getComponentsOidComponentParserRuleCall_1_0());
            	    				
            	    pushFollow(FOLLOW_19);
            	    lv_components_1_0=ruleOidComponent();

            	    state._fsp--;


            	    					if (current==null) {
            	    						current = createModelElementForParent(grammarAccess.getObjectIdentifierValueRule());
            	    					}
            	    					add(
            	    						current,
            	    						"components",
            	    						lv_components_1_0,
            	    						"org.xtext.example.mydsl.MyDsl.OidComponent");
            	    					afterParserOrEnumRuleCall();
            	    				

            	    }


            	    }
            	    break;

            	default :
            	    if ( cnt11 >= 1 ) break loop11;
                        EarlyExitException eee =
                            new EarlyExitException(11, input);
                        throw eee;
                }
                cnt11++;
            } while (true);

            otherlv_2=(Token)match(input,14,FOLLOW_2); 

            			newLeafNode(otherlv_2, grammarAccess.getObjectIdentifierValueAccess().getRightCurlyBracketKeyword_2());
            		

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleObjectIdentifierValue"


    // $ANTLR start "entryRuleOidComponent"
    // InternalMyDsl.g:1252:1: entryRuleOidComponent returns [EObject current=null] : iv_ruleOidComponent= ruleOidComponent EOF ;
    public final EObject entryRuleOidComponent() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleOidComponent = null;


        try {
            // InternalMyDsl.g:1252:53: (iv_ruleOidComponent= ruleOidComponent EOF )
            // InternalMyDsl.g:1253:2: iv_ruleOidComponent= ruleOidComponent EOF
            {
             newCompositeNode(grammarAccess.getOidComponentRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleOidComponent=ruleOidComponent();

            state._fsp--;

             current =iv_ruleOidComponent; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleOidComponent"


    // $ANTLR start "ruleOidComponent"
    // InternalMyDsl.g:1259:1: ruleOidComponent returns [EObject current=null] : ( ( (otherlv_0= RULE_IDENTIFIER ) ) | ( (lv_value_1_0= RULE_INT ) ) ) ;
    public final EObject ruleOidComponent() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_value_1_0=null;


        	enterRule();

        try {
            // InternalMyDsl.g:1265:2: ( ( ( (otherlv_0= RULE_IDENTIFIER ) ) | ( (lv_value_1_0= RULE_INT ) ) ) )
            // InternalMyDsl.g:1266:2: ( ( (otherlv_0= RULE_IDENTIFIER ) ) | ( (lv_value_1_0= RULE_INT ) ) )
            {
            // InternalMyDsl.g:1266:2: ( ( (otherlv_0= RULE_IDENTIFIER ) ) | ( (lv_value_1_0= RULE_INT ) ) )
            int alt12=2;
            int LA12_0 = input.LA(1);

            if ( (LA12_0==RULE_IDENTIFIER) ) {
                alt12=1;
            }
            else if ( (LA12_0==RULE_INT) ) {
                alt12=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 12, 0, input);

                throw nvae;
            }
            switch (alt12) {
                case 1 :
                    // InternalMyDsl.g:1267:3: ( (otherlv_0= RULE_IDENTIFIER ) )
                    {
                    // InternalMyDsl.g:1267:3: ( (otherlv_0= RULE_IDENTIFIER ) )
                    // InternalMyDsl.g:1268:4: (otherlv_0= RULE_IDENTIFIER )
                    {
                    // InternalMyDsl.g:1268:4: (otherlv_0= RULE_IDENTIFIER )
                    // InternalMyDsl.g:1269:5: otherlv_0= RULE_IDENTIFIER
                    {

                    					if (current==null) {
                    						current = createModelElement(grammarAccess.getOidComponentRule());
                    					}
                    				
                    otherlv_0=(Token)match(input,RULE_IDENTIFIER,FOLLOW_2); 

                    					newLeafNode(otherlv_0, grammarAccess.getOidComponentAccess().getNameDefinitionCrossReference_0_0());
                    				

                    }


                    }


                    }
                    break;
                case 2 :
                    // InternalMyDsl.g:1281:3: ( (lv_value_1_0= RULE_INT ) )
                    {
                    // InternalMyDsl.g:1281:3: ( (lv_value_1_0= RULE_INT ) )
                    // InternalMyDsl.g:1282:4: (lv_value_1_0= RULE_INT )
                    {
                    // InternalMyDsl.g:1282:4: (lv_value_1_0= RULE_INT )
                    // InternalMyDsl.g:1283:5: lv_value_1_0= RULE_INT
                    {
                    lv_value_1_0=(Token)match(input,RULE_INT,FOLLOW_2); 

                    					newLeafNode(lv_value_1_0, grammarAccess.getOidComponentAccess().getValueINTTerminalRuleCall_1_0());
                    				

                    					if (current==null) {
                    						current = createModelElement(grammarAccess.getOidComponentRule());
                    					}
                    					setWithLastConsumed(
                    						current,
                    						"value",
                    						lv_value_1_0,
                    						"org.eclipse.xtext.common.Terminals.INT");
                    				

                    }


                    }


                    }
                    break;

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleOidComponent"


    // $ANTLR start "entryRuleModuleIdentityDefinition"
    // InternalMyDsl.g:1303:1: entryRuleModuleIdentityDefinition returns [EObject current=null] : iv_ruleModuleIdentityDefinition= ruleModuleIdentityDefinition EOF ;
    public final EObject entryRuleModuleIdentityDefinition() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleModuleIdentityDefinition = null;


        try {
            // InternalMyDsl.g:1303:65: (iv_ruleModuleIdentityDefinition= ruleModuleIdentityDefinition EOF )
            // InternalMyDsl.g:1304:2: iv_ruleModuleIdentityDefinition= ruleModuleIdentityDefinition EOF
            {
             newCompositeNode(grammarAccess.getModuleIdentityDefinitionRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleModuleIdentityDefinition=ruleModuleIdentityDefinition();

            state._fsp--;

             current =iv_ruleModuleIdentityDefinition; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleModuleIdentityDefinition"


    // $ANTLR start "ruleModuleIdentityDefinition"
    // InternalMyDsl.g:1310:1: ruleModuleIdentityDefinition returns [EObject current=null] : ( ( (lv_name_0_0= RULE_IDENTIFIER ) ) otherlv_1= 'MODULE-IDENTITY' otherlv_2= 'LAST-UPDATED' ( (lv_lastUpdated_3_0= RULE_QUOTED_STRING ) ) otherlv_4= 'ORGANIZATION' ( (lv_organization_5_0= RULE_QUOTED_STRING ) ) otherlv_6= 'CONTACT-INFO' ( (lv_contactInfo_7_0= RULE_QUOTED_STRING ) ) otherlv_8= 'DESCRIPTION' ( (lv_description_9_0= RULE_QUOTED_STRING ) ) ( (lv_revisionClauses_10_0= ruleRevisionClause ) )* otherlv_11= '::=' ( (lv_value_12_0= ruleValue ) ) ) ;
    public final EObject ruleModuleIdentityDefinition() throws RecognitionException {
        EObject current = null;

        Token lv_name_0_0=null;
        Token otherlv_1=null;
        Token otherlv_2=null;
        Token lv_lastUpdated_3_0=null;
        Token otherlv_4=null;
        Token lv_organization_5_0=null;
        Token otherlv_6=null;
        Token lv_contactInfo_7_0=null;
        Token otherlv_8=null;
        Token lv_description_9_0=null;
        Token otherlv_11=null;
        EObject lv_revisionClauses_10_0 = null;

        EObject lv_value_12_0 = null;



        	enterRule();

        try {
            // InternalMyDsl.g:1316:2: ( ( ( (lv_name_0_0= RULE_IDENTIFIER ) ) otherlv_1= 'MODULE-IDENTITY' otherlv_2= 'LAST-UPDATED' ( (lv_lastUpdated_3_0= RULE_QUOTED_STRING ) ) otherlv_4= 'ORGANIZATION' ( (lv_organization_5_0= RULE_QUOTED_STRING ) ) otherlv_6= 'CONTACT-INFO' ( (lv_contactInfo_7_0= RULE_QUOTED_STRING ) ) otherlv_8= 'DESCRIPTION' ( (lv_description_9_0= RULE_QUOTED_STRING ) ) ( (lv_revisionClauses_10_0= ruleRevisionClause ) )* otherlv_11= '::=' ( (lv_value_12_0= ruleValue ) ) ) )
            // InternalMyDsl.g:1317:2: ( ( (lv_name_0_0= RULE_IDENTIFIER ) ) otherlv_1= 'MODULE-IDENTITY' otherlv_2= 'LAST-UPDATED' ( (lv_lastUpdated_3_0= RULE_QUOTED_STRING ) ) otherlv_4= 'ORGANIZATION' ( (lv_organization_5_0= RULE_QUOTED_STRING ) ) otherlv_6= 'CONTACT-INFO' ( (lv_contactInfo_7_0= RULE_QUOTED_STRING ) ) otherlv_8= 'DESCRIPTION' ( (lv_description_9_0= RULE_QUOTED_STRING ) ) ( (lv_revisionClauses_10_0= ruleRevisionClause ) )* otherlv_11= '::=' ( (lv_value_12_0= ruleValue ) ) )
            {
            // InternalMyDsl.g:1317:2: ( ( (lv_name_0_0= RULE_IDENTIFIER ) ) otherlv_1= 'MODULE-IDENTITY' otherlv_2= 'LAST-UPDATED' ( (lv_lastUpdated_3_0= RULE_QUOTED_STRING ) ) otherlv_4= 'ORGANIZATION' ( (lv_organization_5_0= RULE_QUOTED_STRING ) ) otherlv_6= 'CONTACT-INFO' ( (lv_contactInfo_7_0= RULE_QUOTED_STRING ) ) otherlv_8= 'DESCRIPTION' ( (lv_description_9_0= RULE_QUOTED_STRING ) ) ( (lv_revisionClauses_10_0= ruleRevisionClause ) )* otherlv_11= '::=' ( (lv_value_12_0= ruleValue ) ) )
            // InternalMyDsl.g:1318:3: ( (lv_name_0_0= RULE_IDENTIFIER ) ) otherlv_1= 'MODULE-IDENTITY' otherlv_2= 'LAST-UPDATED' ( (lv_lastUpdated_3_0= RULE_QUOTED_STRING ) ) otherlv_4= 'ORGANIZATION' ( (lv_organization_5_0= RULE_QUOTED_STRING ) ) otherlv_6= 'CONTACT-INFO' ( (lv_contactInfo_7_0= RULE_QUOTED_STRING ) ) otherlv_8= 'DESCRIPTION' ( (lv_description_9_0= RULE_QUOTED_STRING ) ) ( (lv_revisionClauses_10_0= ruleRevisionClause ) )* otherlv_11= '::=' ( (lv_value_12_0= ruleValue ) )
            {
            // InternalMyDsl.g:1318:3: ( (lv_name_0_0= RULE_IDENTIFIER ) )
            // InternalMyDsl.g:1319:4: (lv_name_0_0= RULE_IDENTIFIER )
            {
            // InternalMyDsl.g:1319:4: (lv_name_0_0= RULE_IDENTIFIER )
            // InternalMyDsl.g:1320:5: lv_name_0_0= RULE_IDENTIFIER
            {
            lv_name_0_0=(Token)match(input,RULE_IDENTIFIER,FOLLOW_20); 

            					newLeafNode(lv_name_0_0, grammarAccess.getModuleIdentityDefinitionAccess().getNameIDENTIFIERTerminalRuleCall_0_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getModuleIdentityDefinitionRule());
            					}
            					setWithLastConsumed(
            						current,
            						"name",
            						lv_name_0_0,
            						"org.xtext.example.mydsl.MyDsl.IDENTIFIER");
            				

            }


            }

            otherlv_1=(Token)match(input,37,FOLLOW_21); 

            			newLeafNode(otherlv_1, grammarAccess.getModuleIdentityDefinitionAccess().getMODULEIDENTITYKeyword_1());
            		
            otherlv_2=(Token)match(input,38,FOLLOW_22); 

            			newLeafNode(otherlv_2, grammarAccess.getModuleIdentityDefinitionAccess().getLASTUPDATEDKeyword_2());
            		
            // InternalMyDsl.g:1344:3: ( (lv_lastUpdated_3_0= RULE_QUOTED_STRING ) )
            // InternalMyDsl.g:1345:4: (lv_lastUpdated_3_0= RULE_QUOTED_STRING )
            {
            // InternalMyDsl.g:1345:4: (lv_lastUpdated_3_0= RULE_QUOTED_STRING )
            // InternalMyDsl.g:1346:5: lv_lastUpdated_3_0= RULE_QUOTED_STRING
            {
            lv_lastUpdated_3_0=(Token)match(input,RULE_QUOTED_STRING,FOLLOW_23); 

            					newLeafNode(lv_lastUpdated_3_0, grammarAccess.getModuleIdentityDefinitionAccess().getLastUpdatedQUOTED_STRINGTerminalRuleCall_3_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getModuleIdentityDefinitionRule());
            					}
            					setWithLastConsumed(
            						current,
            						"lastUpdated",
            						lv_lastUpdated_3_0,
            						"org.xtext.example.mydsl.MyDsl.QUOTED_STRING");
            				

            }


            }

            otherlv_4=(Token)match(input,39,FOLLOW_22); 

            			newLeafNode(otherlv_4, grammarAccess.getModuleIdentityDefinitionAccess().getORGANIZATIONKeyword_4());
            		
            // InternalMyDsl.g:1366:3: ( (lv_organization_5_0= RULE_QUOTED_STRING ) )
            // InternalMyDsl.g:1367:4: (lv_organization_5_0= RULE_QUOTED_STRING )
            {
            // InternalMyDsl.g:1367:4: (lv_organization_5_0= RULE_QUOTED_STRING )
            // InternalMyDsl.g:1368:5: lv_organization_5_0= RULE_QUOTED_STRING
            {
            lv_organization_5_0=(Token)match(input,RULE_QUOTED_STRING,FOLLOW_24); 

            					newLeafNode(lv_organization_5_0, grammarAccess.getModuleIdentityDefinitionAccess().getOrganizationQUOTED_STRINGTerminalRuleCall_5_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getModuleIdentityDefinitionRule());
            					}
            					setWithLastConsumed(
            						current,
            						"organization",
            						lv_organization_5_0,
            						"org.xtext.example.mydsl.MyDsl.QUOTED_STRING");
            				

            }


            }

            otherlv_6=(Token)match(input,40,FOLLOW_22); 

            			newLeafNode(otherlv_6, grammarAccess.getModuleIdentityDefinitionAccess().getCONTACTINFOKeyword_6());
            		
            // InternalMyDsl.g:1388:3: ( (lv_contactInfo_7_0= RULE_QUOTED_STRING ) )
            // InternalMyDsl.g:1389:4: (lv_contactInfo_7_0= RULE_QUOTED_STRING )
            {
            // InternalMyDsl.g:1389:4: (lv_contactInfo_7_0= RULE_QUOTED_STRING )
            // InternalMyDsl.g:1390:5: lv_contactInfo_7_0= RULE_QUOTED_STRING
            {
            lv_contactInfo_7_0=(Token)match(input,RULE_QUOTED_STRING,FOLLOW_25); 

            					newLeafNode(lv_contactInfo_7_0, grammarAccess.getModuleIdentityDefinitionAccess().getContactInfoQUOTED_STRINGTerminalRuleCall_7_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getModuleIdentityDefinitionRule());
            					}
            					setWithLastConsumed(
            						current,
            						"contactInfo",
            						lv_contactInfo_7_0,
            						"org.xtext.example.mydsl.MyDsl.QUOTED_STRING");
            				

            }


            }

            otherlv_8=(Token)match(input,41,FOLLOW_22); 

            			newLeafNode(otherlv_8, grammarAccess.getModuleIdentityDefinitionAccess().getDESCRIPTIONKeyword_8());
            		
            // InternalMyDsl.g:1410:3: ( (lv_description_9_0= RULE_QUOTED_STRING ) )
            // InternalMyDsl.g:1411:4: (lv_description_9_0= RULE_QUOTED_STRING )
            {
            // InternalMyDsl.g:1411:4: (lv_description_9_0= RULE_QUOTED_STRING )
            // InternalMyDsl.g:1412:5: lv_description_9_0= RULE_QUOTED_STRING
            {
            lv_description_9_0=(Token)match(input,RULE_QUOTED_STRING,FOLLOW_26); 

            					newLeafNode(lv_description_9_0, grammarAccess.getModuleIdentityDefinitionAccess().getDescriptionQUOTED_STRINGTerminalRuleCall_9_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getModuleIdentityDefinitionRule());
            					}
            					setWithLastConsumed(
            						current,
            						"description",
            						lv_description_9_0,
            						"org.xtext.example.mydsl.MyDsl.QUOTED_STRING");
            				

            }


            }

            // InternalMyDsl.g:1428:3: ( (lv_revisionClauses_10_0= ruleRevisionClause ) )*
            loop13:
            do {
                int alt13=2;
                int LA13_0 = input.LA(1);

                if ( (LA13_0==49) ) {
                    alt13=1;
                }


                switch (alt13) {
            	case 1 :
            	    // InternalMyDsl.g:1429:4: (lv_revisionClauses_10_0= ruleRevisionClause )
            	    {
            	    // InternalMyDsl.g:1429:4: (lv_revisionClauses_10_0= ruleRevisionClause )
            	    // InternalMyDsl.g:1430:5: lv_revisionClauses_10_0= ruleRevisionClause
            	    {

            	    					newCompositeNode(grammarAccess.getModuleIdentityDefinitionAccess().getRevisionClausesRevisionClauseParserRuleCall_10_0());
            	    				
            	    pushFollow(FOLLOW_26);
            	    lv_revisionClauses_10_0=ruleRevisionClause();

            	    state._fsp--;


            	    					if (current==null) {
            	    						current = createModelElementForParent(grammarAccess.getModuleIdentityDefinitionRule());
            	    					}
            	    					add(
            	    						current,
            	    						"revisionClauses",
            	    						lv_revisionClauses_10_0,
            	    						"org.xtext.example.mydsl.MyDsl.RevisionClause");
            	    					afterParserOrEnumRuleCall();
            	    				

            	    }


            	    }
            	    break;

            	default :
            	    break loop13;
                }
            } while (true);

            otherlv_11=(Token)match(input,16,FOLLOW_17); 

            			newLeafNode(otherlv_11, grammarAccess.getModuleIdentityDefinitionAccess().getColonColonEqualsSignKeyword_11());
            		
            // InternalMyDsl.g:1451:3: ( (lv_value_12_0= ruleValue ) )
            // InternalMyDsl.g:1452:4: (lv_value_12_0= ruleValue )
            {
            // InternalMyDsl.g:1452:4: (lv_value_12_0= ruleValue )
            // InternalMyDsl.g:1453:5: lv_value_12_0= ruleValue
            {

            					newCompositeNode(grammarAccess.getModuleIdentityDefinitionAccess().getValueValueParserRuleCall_12_0());
            				
            pushFollow(FOLLOW_2);
            lv_value_12_0=ruleValue();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getModuleIdentityDefinitionRule());
            					}
            					set(
            						current,
            						"value",
            						lv_value_12_0,
            						"org.xtext.example.mydsl.MyDsl.Value");
            					afterParserOrEnumRuleCall();
            				

            }


            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleModuleIdentityDefinition"


    // $ANTLR start "entryRuleObjectTypeDefinition"
    // InternalMyDsl.g:1474:1: entryRuleObjectTypeDefinition returns [EObject current=null] : iv_ruleObjectTypeDefinition= ruleObjectTypeDefinition EOF ;
    public final EObject entryRuleObjectTypeDefinition() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleObjectTypeDefinition = null;


        try {
            // InternalMyDsl.g:1474:61: (iv_ruleObjectTypeDefinition= ruleObjectTypeDefinition EOF )
            // InternalMyDsl.g:1475:2: iv_ruleObjectTypeDefinition= ruleObjectTypeDefinition EOF
            {
             newCompositeNode(grammarAccess.getObjectTypeDefinitionRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleObjectTypeDefinition=ruleObjectTypeDefinition();

            state._fsp--;

             current =iv_ruleObjectTypeDefinition; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleObjectTypeDefinition"


    // $ANTLR start "ruleObjectTypeDefinition"
    // InternalMyDsl.g:1481:1: ruleObjectTypeDefinition returns [EObject current=null] : ( ( (lv_name_0_0= RULE_IDENTIFIER ) ) otherlv_1= 'OBJECT-TYPE' (otherlv_2= 'SYNTAX' ( (lv_syntax_3_0= ruleType ) ) )? (otherlv_4= 'UNITS' ( (lv_units_5_0= RULE_QUOTED_STRING ) ) )? otherlv_6= 'MAX-ACCESS' ( (lv_maxAccess_7_0= ruleMaxAccess ) ) otherlv_8= 'STATUS' ( (lv_status_9_0= ruleStatus ) ) otherlv_10= 'DESCRIPTION' ( (lv_description_11_0= RULE_QUOTED_STRING ) ) ( ( (lv_reference_12_0= 'REFERENCE' ) ) ( (lv_ref_13_0= RULE_QUOTED_STRING ) ) )? otherlv_14= '::=' ( (lv_value_15_0= ruleValue ) ) ) ;
    public final EObject ruleObjectTypeDefinition() throws RecognitionException {
        EObject current = null;

        Token lv_name_0_0=null;
        Token otherlv_1=null;
        Token otherlv_2=null;
        Token otherlv_4=null;
        Token lv_units_5_0=null;
        Token otherlv_6=null;
        Token otherlv_8=null;
        Token otherlv_10=null;
        Token lv_description_11_0=null;
        Token lv_reference_12_0=null;
        Token lv_ref_13_0=null;
        Token otherlv_14=null;
        EObject lv_syntax_3_0 = null;

        EObject lv_maxAccess_7_0 = null;

        EObject lv_status_9_0 = null;

        EObject lv_value_15_0 = null;



        	enterRule();

        try {
            // InternalMyDsl.g:1487:2: ( ( ( (lv_name_0_0= RULE_IDENTIFIER ) ) otherlv_1= 'OBJECT-TYPE' (otherlv_2= 'SYNTAX' ( (lv_syntax_3_0= ruleType ) ) )? (otherlv_4= 'UNITS' ( (lv_units_5_0= RULE_QUOTED_STRING ) ) )? otherlv_6= 'MAX-ACCESS' ( (lv_maxAccess_7_0= ruleMaxAccess ) ) otherlv_8= 'STATUS' ( (lv_status_9_0= ruleStatus ) ) otherlv_10= 'DESCRIPTION' ( (lv_description_11_0= RULE_QUOTED_STRING ) ) ( ( (lv_reference_12_0= 'REFERENCE' ) ) ( (lv_ref_13_0= RULE_QUOTED_STRING ) ) )? otherlv_14= '::=' ( (lv_value_15_0= ruleValue ) ) ) )
            // InternalMyDsl.g:1488:2: ( ( (lv_name_0_0= RULE_IDENTIFIER ) ) otherlv_1= 'OBJECT-TYPE' (otherlv_2= 'SYNTAX' ( (lv_syntax_3_0= ruleType ) ) )? (otherlv_4= 'UNITS' ( (lv_units_5_0= RULE_QUOTED_STRING ) ) )? otherlv_6= 'MAX-ACCESS' ( (lv_maxAccess_7_0= ruleMaxAccess ) ) otherlv_8= 'STATUS' ( (lv_status_9_0= ruleStatus ) ) otherlv_10= 'DESCRIPTION' ( (lv_description_11_0= RULE_QUOTED_STRING ) ) ( ( (lv_reference_12_0= 'REFERENCE' ) ) ( (lv_ref_13_0= RULE_QUOTED_STRING ) ) )? otherlv_14= '::=' ( (lv_value_15_0= ruleValue ) ) )
            {
            // InternalMyDsl.g:1488:2: ( ( (lv_name_0_0= RULE_IDENTIFIER ) ) otherlv_1= 'OBJECT-TYPE' (otherlv_2= 'SYNTAX' ( (lv_syntax_3_0= ruleType ) ) )? (otherlv_4= 'UNITS' ( (lv_units_5_0= RULE_QUOTED_STRING ) ) )? otherlv_6= 'MAX-ACCESS' ( (lv_maxAccess_7_0= ruleMaxAccess ) ) otherlv_8= 'STATUS' ( (lv_status_9_0= ruleStatus ) ) otherlv_10= 'DESCRIPTION' ( (lv_description_11_0= RULE_QUOTED_STRING ) ) ( ( (lv_reference_12_0= 'REFERENCE' ) ) ( (lv_ref_13_0= RULE_QUOTED_STRING ) ) )? otherlv_14= '::=' ( (lv_value_15_0= ruleValue ) ) )
            // InternalMyDsl.g:1489:3: ( (lv_name_0_0= RULE_IDENTIFIER ) ) otherlv_1= 'OBJECT-TYPE' (otherlv_2= 'SYNTAX' ( (lv_syntax_3_0= ruleType ) ) )? (otherlv_4= 'UNITS' ( (lv_units_5_0= RULE_QUOTED_STRING ) ) )? otherlv_6= 'MAX-ACCESS' ( (lv_maxAccess_7_0= ruleMaxAccess ) ) otherlv_8= 'STATUS' ( (lv_status_9_0= ruleStatus ) ) otherlv_10= 'DESCRIPTION' ( (lv_description_11_0= RULE_QUOTED_STRING ) ) ( ( (lv_reference_12_0= 'REFERENCE' ) ) ( (lv_ref_13_0= RULE_QUOTED_STRING ) ) )? otherlv_14= '::=' ( (lv_value_15_0= ruleValue ) )
            {
            // InternalMyDsl.g:1489:3: ( (lv_name_0_0= RULE_IDENTIFIER ) )
            // InternalMyDsl.g:1490:4: (lv_name_0_0= RULE_IDENTIFIER )
            {
            // InternalMyDsl.g:1490:4: (lv_name_0_0= RULE_IDENTIFIER )
            // InternalMyDsl.g:1491:5: lv_name_0_0= RULE_IDENTIFIER
            {
            lv_name_0_0=(Token)match(input,RULE_IDENTIFIER,FOLLOW_27); 

            					newLeafNode(lv_name_0_0, grammarAccess.getObjectTypeDefinitionAccess().getNameIDENTIFIERTerminalRuleCall_0_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getObjectTypeDefinitionRule());
            					}
            					setWithLastConsumed(
            						current,
            						"name",
            						lv_name_0_0,
            						"org.xtext.example.mydsl.MyDsl.IDENTIFIER");
            				

            }


            }

            otherlv_1=(Token)match(input,42,FOLLOW_28); 

            			newLeafNode(otherlv_1, grammarAccess.getObjectTypeDefinitionAccess().getOBJECTTYPEKeyword_1());
            		
            // InternalMyDsl.g:1511:3: (otherlv_2= 'SYNTAX' ( (lv_syntax_3_0= ruleType ) ) )?
            int alt14=2;
            int LA14_0 = input.LA(1);

            if ( (LA14_0==43) ) {
                alt14=1;
            }
            switch (alt14) {
                case 1 :
                    // InternalMyDsl.g:1512:4: otherlv_2= 'SYNTAX' ( (lv_syntax_3_0= ruleType ) )
                    {
                    otherlv_2=(Token)match(input,43,FOLLOW_12); 

                    				newLeafNode(otherlv_2, grammarAccess.getObjectTypeDefinitionAccess().getSYNTAXKeyword_2_0());
                    			
                    // InternalMyDsl.g:1516:4: ( (lv_syntax_3_0= ruleType ) )
                    // InternalMyDsl.g:1517:5: (lv_syntax_3_0= ruleType )
                    {
                    // InternalMyDsl.g:1517:5: (lv_syntax_3_0= ruleType )
                    // InternalMyDsl.g:1518:6: lv_syntax_3_0= ruleType
                    {

                    						newCompositeNode(grammarAccess.getObjectTypeDefinitionAccess().getSyntaxTypeParserRuleCall_2_1_0());
                    					
                    pushFollow(FOLLOW_29);
                    lv_syntax_3_0=ruleType();

                    state._fsp--;


                    						if (current==null) {
                    							current = createModelElementForParent(grammarAccess.getObjectTypeDefinitionRule());
                    						}
                    						set(
                    							current,
                    							"syntax",
                    							lv_syntax_3_0,
                    							"org.xtext.example.mydsl.MyDsl.Type");
                    						afterParserOrEnumRuleCall();
                    					

                    }


                    }


                    }
                    break;

            }

            // InternalMyDsl.g:1536:3: (otherlv_4= 'UNITS' ( (lv_units_5_0= RULE_QUOTED_STRING ) ) )?
            int alt15=2;
            int LA15_0 = input.LA(1);

            if ( (LA15_0==44) ) {
                alt15=1;
            }
            switch (alt15) {
                case 1 :
                    // InternalMyDsl.g:1537:4: otherlv_4= 'UNITS' ( (lv_units_5_0= RULE_QUOTED_STRING ) )
                    {
                    otherlv_4=(Token)match(input,44,FOLLOW_22); 

                    				newLeafNode(otherlv_4, grammarAccess.getObjectTypeDefinitionAccess().getUNITSKeyword_3_0());
                    			
                    // InternalMyDsl.g:1541:4: ( (lv_units_5_0= RULE_QUOTED_STRING ) )
                    // InternalMyDsl.g:1542:5: (lv_units_5_0= RULE_QUOTED_STRING )
                    {
                    // InternalMyDsl.g:1542:5: (lv_units_5_0= RULE_QUOTED_STRING )
                    // InternalMyDsl.g:1543:6: lv_units_5_0= RULE_QUOTED_STRING
                    {
                    lv_units_5_0=(Token)match(input,RULE_QUOTED_STRING,FOLLOW_30); 

                    						newLeafNode(lv_units_5_0, grammarAccess.getObjectTypeDefinitionAccess().getUnitsQUOTED_STRINGTerminalRuleCall_3_1_0());
                    					

                    						if (current==null) {
                    							current = createModelElement(grammarAccess.getObjectTypeDefinitionRule());
                    						}
                    						setWithLastConsumed(
                    							current,
                    							"units",
                    							lv_units_5_0,
                    							"org.xtext.example.mydsl.MyDsl.QUOTED_STRING");
                    					

                    }


                    }


                    }
                    break;

            }

            otherlv_6=(Token)match(input,45,FOLLOW_31); 

            			newLeafNode(otherlv_6, grammarAccess.getObjectTypeDefinitionAccess().getMAXACCESSKeyword_4());
            		
            // InternalMyDsl.g:1564:3: ( (lv_maxAccess_7_0= ruleMaxAccess ) )
            // InternalMyDsl.g:1565:4: (lv_maxAccess_7_0= ruleMaxAccess )
            {
            // InternalMyDsl.g:1565:4: (lv_maxAccess_7_0= ruleMaxAccess )
            // InternalMyDsl.g:1566:5: lv_maxAccess_7_0= ruleMaxAccess
            {

            					newCompositeNode(grammarAccess.getObjectTypeDefinitionAccess().getMaxAccessMaxAccessParserRuleCall_5_0());
            				
            pushFollow(FOLLOW_32);
            lv_maxAccess_7_0=ruleMaxAccess();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getObjectTypeDefinitionRule());
            					}
            					set(
            						current,
            						"maxAccess",
            						lv_maxAccess_7_0,
            						"org.xtext.example.mydsl.MyDsl.MaxAccess");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_8=(Token)match(input,46,FOLLOW_33); 

            			newLeafNode(otherlv_8, grammarAccess.getObjectTypeDefinitionAccess().getSTATUSKeyword_6());
            		
            // InternalMyDsl.g:1587:3: ( (lv_status_9_0= ruleStatus ) )
            // InternalMyDsl.g:1588:4: (lv_status_9_0= ruleStatus )
            {
            // InternalMyDsl.g:1588:4: (lv_status_9_0= ruleStatus )
            // InternalMyDsl.g:1589:5: lv_status_9_0= ruleStatus
            {

            					newCompositeNode(grammarAccess.getObjectTypeDefinitionAccess().getStatusStatusParserRuleCall_7_0());
            				
            pushFollow(FOLLOW_25);
            lv_status_9_0=ruleStatus();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getObjectTypeDefinitionRule());
            					}
            					set(
            						current,
            						"status",
            						lv_status_9_0,
            						"org.xtext.example.mydsl.MyDsl.Status");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_10=(Token)match(input,41,FOLLOW_22); 

            			newLeafNode(otherlv_10, grammarAccess.getObjectTypeDefinitionAccess().getDESCRIPTIONKeyword_8());
            		
            // InternalMyDsl.g:1610:3: ( (lv_description_11_0= RULE_QUOTED_STRING ) )
            // InternalMyDsl.g:1611:4: (lv_description_11_0= RULE_QUOTED_STRING )
            {
            // InternalMyDsl.g:1611:4: (lv_description_11_0= RULE_QUOTED_STRING )
            // InternalMyDsl.g:1612:5: lv_description_11_0= RULE_QUOTED_STRING
            {
            lv_description_11_0=(Token)match(input,RULE_QUOTED_STRING,FOLLOW_34); 

            					newLeafNode(lv_description_11_0, grammarAccess.getObjectTypeDefinitionAccess().getDescriptionQUOTED_STRINGTerminalRuleCall_9_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getObjectTypeDefinitionRule());
            					}
            					setWithLastConsumed(
            						current,
            						"description",
            						lv_description_11_0,
            						"org.xtext.example.mydsl.MyDsl.QUOTED_STRING");
            				

            }


            }

            // InternalMyDsl.g:1628:3: ( ( (lv_reference_12_0= 'REFERENCE' ) ) ( (lv_ref_13_0= RULE_QUOTED_STRING ) ) )?
            int alt16=2;
            int LA16_0 = input.LA(1);

            if ( (LA16_0==47) ) {
                alt16=1;
            }
            switch (alt16) {
                case 1 :
                    // InternalMyDsl.g:1629:4: ( (lv_reference_12_0= 'REFERENCE' ) ) ( (lv_ref_13_0= RULE_QUOTED_STRING ) )
                    {
                    // InternalMyDsl.g:1629:4: ( (lv_reference_12_0= 'REFERENCE' ) )
                    // InternalMyDsl.g:1630:5: (lv_reference_12_0= 'REFERENCE' )
                    {
                    // InternalMyDsl.g:1630:5: (lv_reference_12_0= 'REFERENCE' )
                    // InternalMyDsl.g:1631:6: lv_reference_12_0= 'REFERENCE'
                    {
                    lv_reference_12_0=(Token)match(input,47,FOLLOW_22); 

                    						newLeafNode(lv_reference_12_0, grammarAccess.getObjectTypeDefinitionAccess().getReferenceREFERENCEKeyword_10_0_0());
                    					

                    						if (current==null) {
                    							current = createModelElement(grammarAccess.getObjectTypeDefinitionRule());
                    						}
                    						setWithLastConsumed(current, "reference", lv_reference_12_0, "REFERENCE");
                    					

                    }


                    }

                    // InternalMyDsl.g:1643:4: ( (lv_ref_13_0= RULE_QUOTED_STRING ) )
                    // InternalMyDsl.g:1644:5: (lv_ref_13_0= RULE_QUOTED_STRING )
                    {
                    // InternalMyDsl.g:1644:5: (lv_ref_13_0= RULE_QUOTED_STRING )
                    // InternalMyDsl.g:1645:6: lv_ref_13_0= RULE_QUOTED_STRING
                    {
                    lv_ref_13_0=(Token)match(input,RULE_QUOTED_STRING,FOLLOW_7); 

                    						newLeafNode(lv_ref_13_0, grammarAccess.getObjectTypeDefinitionAccess().getRefQUOTED_STRINGTerminalRuleCall_10_1_0());
                    					

                    						if (current==null) {
                    							current = createModelElement(grammarAccess.getObjectTypeDefinitionRule());
                    						}
                    						setWithLastConsumed(
                    							current,
                    							"ref",
                    							lv_ref_13_0,
                    							"org.xtext.example.mydsl.MyDsl.QUOTED_STRING");
                    					

                    }


                    }


                    }
                    break;

            }

            otherlv_14=(Token)match(input,16,FOLLOW_17); 

            			newLeafNode(otherlv_14, grammarAccess.getObjectTypeDefinitionAccess().getColonColonEqualsSignKeyword_11());
            		
            // InternalMyDsl.g:1666:3: ( (lv_value_15_0= ruleValue ) )
            // InternalMyDsl.g:1667:4: (lv_value_15_0= ruleValue )
            {
            // InternalMyDsl.g:1667:4: (lv_value_15_0= ruleValue )
            // InternalMyDsl.g:1668:5: lv_value_15_0= ruleValue
            {

            					newCompositeNode(grammarAccess.getObjectTypeDefinitionAccess().getValueValueParserRuleCall_12_0());
            				
            pushFollow(FOLLOW_2);
            lv_value_15_0=ruleValue();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getObjectTypeDefinitionRule());
            					}
            					set(
            						current,
            						"value",
            						lv_value_15_0,
            						"org.xtext.example.mydsl.MyDsl.Value");
            					afterParserOrEnumRuleCall();
            				

            }


            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleObjectTypeDefinition"


    // $ANTLR start "entryRuleObjectIdentityDefinition"
    // InternalMyDsl.g:1689:1: entryRuleObjectIdentityDefinition returns [EObject current=null] : iv_ruleObjectIdentityDefinition= ruleObjectIdentityDefinition EOF ;
    public final EObject entryRuleObjectIdentityDefinition() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleObjectIdentityDefinition = null;


        try {
            // InternalMyDsl.g:1689:65: (iv_ruleObjectIdentityDefinition= ruleObjectIdentityDefinition EOF )
            // InternalMyDsl.g:1690:2: iv_ruleObjectIdentityDefinition= ruleObjectIdentityDefinition EOF
            {
             newCompositeNode(grammarAccess.getObjectIdentityDefinitionRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleObjectIdentityDefinition=ruleObjectIdentityDefinition();

            state._fsp--;

             current =iv_ruleObjectIdentityDefinition; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleObjectIdentityDefinition"


    // $ANTLR start "ruleObjectIdentityDefinition"
    // InternalMyDsl.g:1696:1: ruleObjectIdentityDefinition returns [EObject current=null] : ( ( (lv_name_0_0= RULE_IDENTIFIER ) ) otherlv_1= 'OBJECT' otherlv_2= 'IDENTITY' otherlv_3= 'STATUS' ( (lv_status_4_0= ruleStatus ) ) otherlv_5= 'DESCRIPTION' ( (lv_description_6_0= RULE_QUOTED_STRING ) ) ( ( (lv_reference_7_0= 'REFERENCE' ) ) ( (lv_ref_8_0= RULE_QUOTED_STRING ) ) )? otherlv_9= '::=' ( (lv_value_10_0= ruleValue ) ) ) ;
    public final EObject ruleObjectIdentityDefinition() throws RecognitionException {
        EObject current = null;

        Token lv_name_0_0=null;
        Token otherlv_1=null;
        Token otherlv_2=null;
        Token otherlv_3=null;
        Token otherlv_5=null;
        Token lv_description_6_0=null;
        Token lv_reference_7_0=null;
        Token lv_ref_8_0=null;
        Token otherlv_9=null;
        EObject lv_status_4_0 = null;

        EObject lv_value_10_0 = null;



        	enterRule();

        try {
            // InternalMyDsl.g:1702:2: ( ( ( (lv_name_0_0= RULE_IDENTIFIER ) ) otherlv_1= 'OBJECT' otherlv_2= 'IDENTITY' otherlv_3= 'STATUS' ( (lv_status_4_0= ruleStatus ) ) otherlv_5= 'DESCRIPTION' ( (lv_description_6_0= RULE_QUOTED_STRING ) ) ( ( (lv_reference_7_0= 'REFERENCE' ) ) ( (lv_ref_8_0= RULE_QUOTED_STRING ) ) )? otherlv_9= '::=' ( (lv_value_10_0= ruleValue ) ) ) )
            // InternalMyDsl.g:1703:2: ( ( (lv_name_0_0= RULE_IDENTIFIER ) ) otherlv_1= 'OBJECT' otherlv_2= 'IDENTITY' otherlv_3= 'STATUS' ( (lv_status_4_0= ruleStatus ) ) otherlv_5= 'DESCRIPTION' ( (lv_description_6_0= RULE_QUOTED_STRING ) ) ( ( (lv_reference_7_0= 'REFERENCE' ) ) ( (lv_ref_8_0= RULE_QUOTED_STRING ) ) )? otherlv_9= '::=' ( (lv_value_10_0= ruleValue ) ) )
            {
            // InternalMyDsl.g:1703:2: ( ( (lv_name_0_0= RULE_IDENTIFIER ) ) otherlv_1= 'OBJECT' otherlv_2= 'IDENTITY' otherlv_3= 'STATUS' ( (lv_status_4_0= ruleStatus ) ) otherlv_5= 'DESCRIPTION' ( (lv_description_6_0= RULE_QUOTED_STRING ) ) ( ( (lv_reference_7_0= 'REFERENCE' ) ) ( (lv_ref_8_0= RULE_QUOTED_STRING ) ) )? otherlv_9= '::=' ( (lv_value_10_0= ruleValue ) ) )
            // InternalMyDsl.g:1704:3: ( (lv_name_0_0= RULE_IDENTIFIER ) ) otherlv_1= 'OBJECT' otherlv_2= 'IDENTITY' otherlv_3= 'STATUS' ( (lv_status_4_0= ruleStatus ) ) otherlv_5= 'DESCRIPTION' ( (lv_description_6_0= RULE_QUOTED_STRING ) ) ( ( (lv_reference_7_0= 'REFERENCE' ) ) ( (lv_ref_8_0= RULE_QUOTED_STRING ) ) )? otherlv_9= '::=' ( (lv_value_10_0= ruleValue ) )
            {
            // InternalMyDsl.g:1704:3: ( (lv_name_0_0= RULE_IDENTIFIER ) )
            // InternalMyDsl.g:1705:4: (lv_name_0_0= RULE_IDENTIFIER )
            {
            // InternalMyDsl.g:1705:4: (lv_name_0_0= RULE_IDENTIFIER )
            // InternalMyDsl.g:1706:5: lv_name_0_0= RULE_IDENTIFIER
            {
            lv_name_0_0=(Token)match(input,RULE_IDENTIFIER,FOLLOW_35); 

            					newLeafNode(lv_name_0_0, grammarAccess.getObjectIdentityDefinitionAccess().getNameIDENTIFIERTerminalRuleCall_0_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getObjectIdentityDefinitionRule());
            					}
            					setWithLastConsumed(
            						current,
            						"name",
            						lv_name_0_0,
            						"org.xtext.example.mydsl.MyDsl.IDENTIFIER");
            				

            }


            }

            otherlv_1=(Token)match(input,25,FOLLOW_36); 

            			newLeafNode(otherlv_1, grammarAccess.getObjectIdentityDefinitionAccess().getOBJECTKeyword_1());
            		
            otherlv_2=(Token)match(input,48,FOLLOW_32); 

            			newLeafNode(otherlv_2, grammarAccess.getObjectIdentityDefinitionAccess().getIDENTITYKeyword_2());
            		
            otherlv_3=(Token)match(input,46,FOLLOW_33); 

            			newLeafNode(otherlv_3, grammarAccess.getObjectIdentityDefinitionAccess().getSTATUSKeyword_3());
            		
            // InternalMyDsl.g:1734:3: ( (lv_status_4_0= ruleStatus ) )
            // InternalMyDsl.g:1735:4: (lv_status_4_0= ruleStatus )
            {
            // InternalMyDsl.g:1735:4: (lv_status_4_0= ruleStatus )
            // InternalMyDsl.g:1736:5: lv_status_4_0= ruleStatus
            {

            					newCompositeNode(grammarAccess.getObjectIdentityDefinitionAccess().getStatusStatusParserRuleCall_4_0());
            				
            pushFollow(FOLLOW_25);
            lv_status_4_0=ruleStatus();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getObjectIdentityDefinitionRule());
            					}
            					set(
            						current,
            						"status",
            						lv_status_4_0,
            						"org.xtext.example.mydsl.MyDsl.Status");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_5=(Token)match(input,41,FOLLOW_22); 

            			newLeafNode(otherlv_5, grammarAccess.getObjectIdentityDefinitionAccess().getDESCRIPTIONKeyword_5());
            		
            // InternalMyDsl.g:1757:3: ( (lv_description_6_0= RULE_QUOTED_STRING ) )
            // InternalMyDsl.g:1758:4: (lv_description_6_0= RULE_QUOTED_STRING )
            {
            // InternalMyDsl.g:1758:4: (lv_description_6_0= RULE_QUOTED_STRING )
            // InternalMyDsl.g:1759:5: lv_description_6_0= RULE_QUOTED_STRING
            {
            lv_description_6_0=(Token)match(input,RULE_QUOTED_STRING,FOLLOW_34); 

            					newLeafNode(lv_description_6_0, grammarAccess.getObjectIdentityDefinitionAccess().getDescriptionQUOTED_STRINGTerminalRuleCall_6_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getObjectIdentityDefinitionRule());
            					}
            					setWithLastConsumed(
            						current,
            						"description",
            						lv_description_6_0,
            						"org.xtext.example.mydsl.MyDsl.QUOTED_STRING");
            				

            }


            }

            // InternalMyDsl.g:1775:3: ( ( (lv_reference_7_0= 'REFERENCE' ) ) ( (lv_ref_8_0= RULE_QUOTED_STRING ) ) )?
            int alt17=2;
            int LA17_0 = input.LA(1);

            if ( (LA17_0==47) ) {
                alt17=1;
            }
            switch (alt17) {
                case 1 :
                    // InternalMyDsl.g:1776:4: ( (lv_reference_7_0= 'REFERENCE' ) ) ( (lv_ref_8_0= RULE_QUOTED_STRING ) )
                    {
                    // InternalMyDsl.g:1776:4: ( (lv_reference_7_0= 'REFERENCE' ) )
                    // InternalMyDsl.g:1777:5: (lv_reference_7_0= 'REFERENCE' )
                    {
                    // InternalMyDsl.g:1777:5: (lv_reference_7_0= 'REFERENCE' )
                    // InternalMyDsl.g:1778:6: lv_reference_7_0= 'REFERENCE'
                    {
                    lv_reference_7_0=(Token)match(input,47,FOLLOW_22); 

                    						newLeafNode(lv_reference_7_0, grammarAccess.getObjectIdentityDefinitionAccess().getReferenceREFERENCEKeyword_7_0_0());
                    					

                    						if (current==null) {
                    							current = createModelElement(grammarAccess.getObjectIdentityDefinitionRule());
                    						}
                    						setWithLastConsumed(current, "reference", lv_reference_7_0, "REFERENCE");
                    					

                    }


                    }

                    // InternalMyDsl.g:1790:4: ( (lv_ref_8_0= RULE_QUOTED_STRING ) )
                    // InternalMyDsl.g:1791:5: (lv_ref_8_0= RULE_QUOTED_STRING )
                    {
                    // InternalMyDsl.g:1791:5: (lv_ref_8_0= RULE_QUOTED_STRING )
                    // InternalMyDsl.g:1792:6: lv_ref_8_0= RULE_QUOTED_STRING
                    {
                    lv_ref_8_0=(Token)match(input,RULE_QUOTED_STRING,FOLLOW_7); 

                    						newLeafNode(lv_ref_8_0, grammarAccess.getObjectIdentityDefinitionAccess().getRefQUOTED_STRINGTerminalRuleCall_7_1_0());
                    					

                    						if (current==null) {
                    							current = createModelElement(grammarAccess.getObjectIdentityDefinitionRule());
                    						}
                    						setWithLastConsumed(
                    							current,
                    							"ref",
                    							lv_ref_8_0,
                    							"org.xtext.example.mydsl.MyDsl.QUOTED_STRING");
                    					

                    }


                    }


                    }
                    break;

            }

            otherlv_9=(Token)match(input,16,FOLLOW_17); 

            			newLeafNode(otherlv_9, grammarAccess.getObjectIdentityDefinitionAccess().getColonColonEqualsSignKeyword_8());
            		
            // InternalMyDsl.g:1813:3: ( (lv_value_10_0= ruleValue ) )
            // InternalMyDsl.g:1814:4: (lv_value_10_0= ruleValue )
            {
            // InternalMyDsl.g:1814:4: (lv_value_10_0= ruleValue )
            // InternalMyDsl.g:1815:5: lv_value_10_0= ruleValue
            {

            					newCompositeNode(grammarAccess.getObjectIdentityDefinitionAccess().getValueValueParserRuleCall_9_0());
            				
            pushFollow(FOLLOW_2);
            lv_value_10_0=ruleValue();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getObjectIdentityDefinitionRule());
            					}
            					set(
            						current,
            						"value",
            						lv_value_10_0,
            						"org.xtext.example.mydsl.MyDsl.Value");
            					afterParserOrEnumRuleCall();
            				

            }


            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleObjectIdentityDefinition"


    // $ANTLR start "entryRuleRevisionClause"
    // InternalMyDsl.g:1836:1: entryRuleRevisionClause returns [EObject current=null] : iv_ruleRevisionClause= ruleRevisionClause EOF ;
    public final EObject entryRuleRevisionClause() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleRevisionClause = null;


        try {
            // InternalMyDsl.g:1836:55: (iv_ruleRevisionClause= ruleRevisionClause EOF )
            // InternalMyDsl.g:1837:2: iv_ruleRevisionClause= ruleRevisionClause EOF
            {
             newCompositeNode(grammarAccess.getRevisionClauseRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleRevisionClause=ruleRevisionClause();

            state._fsp--;

             current =iv_ruleRevisionClause; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleRevisionClause"


    // $ANTLR start "ruleRevisionClause"
    // InternalMyDsl.g:1843:1: ruleRevisionClause returns [EObject current=null] : (otherlv_0= 'REVISION' ( (lv_revisionDate_1_0= RULE_QUOTED_STRING ) ) otherlv_2= 'DESCRIPTION' ( (lv_description_3_0= RULE_QUOTED_STRING ) ) ) ;
    public final EObject ruleRevisionClause() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_revisionDate_1_0=null;
        Token otherlv_2=null;
        Token lv_description_3_0=null;


        	enterRule();

        try {
            // InternalMyDsl.g:1849:2: ( (otherlv_0= 'REVISION' ( (lv_revisionDate_1_0= RULE_QUOTED_STRING ) ) otherlv_2= 'DESCRIPTION' ( (lv_description_3_0= RULE_QUOTED_STRING ) ) ) )
            // InternalMyDsl.g:1850:2: (otherlv_0= 'REVISION' ( (lv_revisionDate_1_0= RULE_QUOTED_STRING ) ) otherlv_2= 'DESCRIPTION' ( (lv_description_3_0= RULE_QUOTED_STRING ) ) )
            {
            // InternalMyDsl.g:1850:2: (otherlv_0= 'REVISION' ( (lv_revisionDate_1_0= RULE_QUOTED_STRING ) ) otherlv_2= 'DESCRIPTION' ( (lv_description_3_0= RULE_QUOTED_STRING ) ) )
            // InternalMyDsl.g:1851:3: otherlv_0= 'REVISION' ( (lv_revisionDate_1_0= RULE_QUOTED_STRING ) ) otherlv_2= 'DESCRIPTION' ( (lv_description_3_0= RULE_QUOTED_STRING ) )
            {
            otherlv_0=(Token)match(input,49,FOLLOW_22); 

            			newLeafNode(otherlv_0, grammarAccess.getRevisionClauseAccess().getREVISIONKeyword_0());
            		
            // InternalMyDsl.g:1855:3: ( (lv_revisionDate_1_0= RULE_QUOTED_STRING ) )
            // InternalMyDsl.g:1856:4: (lv_revisionDate_1_0= RULE_QUOTED_STRING )
            {
            // InternalMyDsl.g:1856:4: (lv_revisionDate_1_0= RULE_QUOTED_STRING )
            // InternalMyDsl.g:1857:5: lv_revisionDate_1_0= RULE_QUOTED_STRING
            {
            lv_revisionDate_1_0=(Token)match(input,RULE_QUOTED_STRING,FOLLOW_25); 

            					newLeafNode(lv_revisionDate_1_0, grammarAccess.getRevisionClauseAccess().getRevisionDateQUOTED_STRINGTerminalRuleCall_1_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getRevisionClauseRule());
            					}
            					setWithLastConsumed(
            						current,
            						"revisionDate",
            						lv_revisionDate_1_0,
            						"org.xtext.example.mydsl.MyDsl.QUOTED_STRING");
            				

            }


            }

            otherlv_2=(Token)match(input,41,FOLLOW_22); 

            			newLeafNode(otherlv_2, grammarAccess.getRevisionClauseAccess().getDESCRIPTIONKeyword_2());
            		
            // InternalMyDsl.g:1877:3: ( (lv_description_3_0= RULE_QUOTED_STRING ) )
            // InternalMyDsl.g:1878:4: (lv_description_3_0= RULE_QUOTED_STRING )
            {
            // InternalMyDsl.g:1878:4: (lv_description_3_0= RULE_QUOTED_STRING )
            // InternalMyDsl.g:1879:5: lv_description_3_0= RULE_QUOTED_STRING
            {
            lv_description_3_0=(Token)match(input,RULE_QUOTED_STRING,FOLLOW_2); 

            					newLeafNode(lv_description_3_0, grammarAccess.getRevisionClauseAccess().getDescriptionQUOTED_STRINGTerminalRuleCall_3_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getRevisionClauseRule());
            					}
            					setWithLastConsumed(
            						current,
            						"description",
            						lv_description_3_0,
            						"org.xtext.example.mydsl.MyDsl.QUOTED_STRING");
            				

            }


            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleRevisionClause"


    // $ANTLR start "entryRuleMaxAccess"
    // InternalMyDsl.g:1899:1: entryRuleMaxAccess returns [EObject current=null] : iv_ruleMaxAccess= ruleMaxAccess EOF ;
    public final EObject entryRuleMaxAccess() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleMaxAccess = null;


        try {
            // InternalMyDsl.g:1899:50: (iv_ruleMaxAccess= ruleMaxAccess EOF )
            // InternalMyDsl.g:1900:2: iv_ruleMaxAccess= ruleMaxAccess EOF
            {
             newCompositeNode(grammarAccess.getMaxAccessRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleMaxAccess=ruleMaxAccess();

            state._fsp--;

             current =iv_ruleMaxAccess; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleMaxAccess"


    // $ANTLR start "ruleMaxAccess"
    // InternalMyDsl.g:1906:1: ruleMaxAccess returns [EObject current=null] : ( ( (lv_notAccesible_0_0= 'not-accessible' ) ) | ( (lv_accessibleForNotify_1_0= 'accessible-for-notify' ) ) | ( (lv_readOnly_2_0= 'read-only' ) ) | ( (lv_readWrite_3_0= 'read-write' ) ) | ( (lv_readCreate_4_0= 'read-create' ) ) ) ;
    public final EObject ruleMaxAccess() throws RecognitionException {
        EObject current = null;

        Token lv_notAccesible_0_0=null;
        Token lv_accessibleForNotify_1_0=null;
        Token lv_readOnly_2_0=null;
        Token lv_readWrite_3_0=null;
        Token lv_readCreate_4_0=null;


        	enterRule();

        try {
            // InternalMyDsl.g:1912:2: ( ( ( (lv_notAccesible_0_0= 'not-accessible' ) ) | ( (lv_accessibleForNotify_1_0= 'accessible-for-notify' ) ) | ( (lv_readOnly_2_0= 'read-only' ) ) | ( (lv_readWrite_3_0= 'read-write' ) ) | ( (lv_readCreate_4_0= 'read-create' ) ) ) )
            // InternalMyDsl.g:1913:2: ( ( (lv_notAccesible_0_0= 'not-accessible' ) ) | ( (lv_accessibleForNotify_1_0= 'accessible-for-notify' ) ) | ( (lv_readOnly_2_0= 'read-only' ) ) | ( (lv_readWrite_3_0= 'read-write' ) ) | ( (lv_readCreate_4_0= 'read-create' ) ) )
            {
            // InternalMyDsl.g:1913:2: ( ( (lv_notAccesible_0_0= 'not-accessible' ) ) | ( (lv_accessibleForNotify_1_0= 'accessible-for-notify' ) ) | ( (lv_readOnly_2_0= 'read-only' ) ) | ( (lv_readWrite_3_0= 'read-write' ) ) | ( (lv_readCreate_4_0= 'read-create' ) ) )
            int alt18=5;
            switch ( input.LA(1) ) {
            case 50:
                {
                alt18=1;
                }
                break;
            case 51:
                {
                alt18=2;
                }
                break;
            case 52:
                {
                alt18=3;
                }
                break;
            case 53:
                {
                alt18=4;
                }
                break;
            case 54:
                {
                alt18=5;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 18, 0, input);

                throw nvae;
            }

            switch (alt18) {
                case 1 :
                    // InternalMyDsl.g:1914:3: ( (lv_notAccesible_0_0= 'not-accessible' ) )
                    {
                    // InternalMyDsl.g:1914:3: ( (lv_notAccesible_0_0= 'not-accessible' ) )
                    // InternalMyDsl.g:1915:4: (lv_notAccesible_0_0= 'not-accessible' )
                    {
                    // InternalMyDsl.g:1915:4: (lv_notAccesible_0_0= 'not-accessible' )
                    // InternalMyDsl.g:1916:5: lv_notAccesible_0_0= 'not-accessible'
                    {
                    lv_notAccesible_0_0=(Token)match(input,50,FOLLOW_2); 

                    					newLeafNode(lv_notAccesible_0_0, grammarAccess.getMaxAccessAccess().getNotAccesibleNotAccessibleKeyword_0_0());
                    				

                    					if (current==null) {
                    						current = createModelElement(grammarAccess.getMaxAccessRule());
                    					}
                    					setWithLastConsumed(current, "notAccesible", lv_notAccesible_0_0 != null, "not-accessible");
                    				

                    }


                    }


                    }
                    break;
                case 2 :
                    // InternalMyDsl.g:1929:3: ( (lv_accessibleForNotify_1_0= 'accessible-for-notify' ) )
                    {
                    // InternalMyDsl.g:1929:3: ( (lv_accessibleForNotify_1_0= 'accessible-for-notify' ) )
                    // InternalMyDsl.g:1930:4: (lv_accessibleForNotify_1_0= 'accessible-for-notify' )
                    {
                    // InternalMyDsl.g:1930:4: (lv_accessibleForNotify_1_0= 'accessible-for-notify' )
                    // InternalMyDsl.g:1931:5: lv_accessibleForNotify_1_0= 'accessible-for-notify'
                    {
                    lv_accessibleForNotify_1_0=(Token)match(input,51,FOLLOW_2); 

                    					newLeafNode(lv_accessibleForNotify_1_0, grammarAccess.getMaxAccessAccess().getAccessibleForNotifyAccessibleForNotifyKeyword_1_0());
                    				

                    					if (current==null) {
                    						current = createModelElement(grammarAccess.getMaxAccessRule());
                    					}
                    					setWithLastConsumed(current, "accessibleForNotify", lv_accessibleForNotify_1_0 != null, "accessible-for-notify");
                    				

                    }


                    }


                    }
                    break;
                case 3 :
                    // InternalMyDsl.g:1944:3: ( (lv_readOnly_2_0= 'read-only' ) )
                    {
                    // InternalMyDsl.g:1944:3: ( (lv_readOnly_2_0= 'read-only' ) )
                    // InternalMyDsl.g:1945:4: (lv_readOnly_2_0= 'read-only' )
                    {
                    // InternalMyDsl.g:1945:4: (lv_readOnly_2_0= 'read-only' )
                    // InternalMyDsl.g:1946:5: lv_readOnly_2_0= 'read-only'
                    {
                    lv_readOnly_2_0=(Token)match(input,52,FOLLOW_2); 

                    					newLeafNode(lv_readOnly_2_0, grammarAccess.getMaxAccessAccess().getReadOnlyReadOnlyKeyword_2_0());
                    				

                    					if (current==null) {
                    						current = createModelElement(grammarAccess.getMaxAccessRule());
                    					}
                    					setWithLastConsumed(current, "readOnly", lv_readOnly_2_0 != null, "read-only");
                    				

                    }


                    }


                    }
                    break;
                case 4 :
                    // InternalMyDsl.g:1959:3: ( (lv_readWrite_3_0= 'read-write' ) )
                    {
                    // InternalMyDsl.g:1959:3: ( (lv_readWrite_3_0= 'read-write' ) )
                    // InternalMyDsl.g:1960:4: (lv_readWrite_3_0= 'read-write' )
                    {
                    // InternalMyDsl.g:1960:4: (lv_readWrite_3_0= 'read-write' )
                    // InternalMyDsl.g:1961:5: lv_readWrite_3_0= 'read-write'
                    {
                    lv_readWrite_3_0=(Token)match(input,53,FOLLOW_2); 

                    					newLeafNode(lv_readWrite_3_0, grammarAccess.getMaxAccessAccess().getReadWriteReadWriteKeyword_3_0());
                    				

                    					if (current==null) {
                    						current = createModelElement(grammarAccess.getMaxAccessRule());
                    					}
                    					setWithLastConsumed(current, "readWrite", lv_readWrite_3_0 != null, "read-write");
                    				

                    }


                    }


                    }
                    break;
                case 5 :
                    // InternalMyDsl.g:1974:3: ( (lv_readCreate_4_0= 'read-create' ) )
                    {
                    // InternalMyDsl.g:1974:3: ( (lv_readCreate_4_0= 'read-create' ) )
                    // InternalMyDsl.g:1975:4: (lv_readCreate_4_0= 'read-create' )
                    {
                    // InternalMyDsl.g:1975:4: (lv_readCreate_4_0= 'read-create' )
                    // InternalMyDsl.g:1976:5: lv_readCreate_4_0= 'read-create'
                    {
                    lv_readCreate_4_0=(Token)match(input,54,FOLLOW_2); 

                    					newLeafNode(lv_readCreate_4_0, grammarAccess.getMaxAccessAccess().getReadCreateReadCreateKeyword_4_0());
                    				

                    					if (current==null) {
                    						current = createModelElement(grammarAccess.getMaxAccessRule());
                    					}
                    					setWithLastConsumed(current, "readCreate", lv_readCreate_4_0 != null, "read-create");
                    				

                    }


                    }


                    }
                    break;

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleMaxAccess"


    // $ANTLR start "entryRuleStatus"
    // InternalMyDsl.g:1992:1: entryRuleStatus returns [EObject current=null] : iv_ruleStatus= ruleStatus EOF ;
    public final EObject entryRuleStatus() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleStatus = null;


        try {
            // InternalMyDsl.g:1992:47: (iv_ruleStatus= ruleStatus EOF )
            // InternalMyDsl.g:1993:2: iv_ruleStatus= ruleStatus EOF
            {
             newCompositeNode(grammarAccess.getStatusRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleStatus=ruleStatus();

            state._fsp--;

             current =iv_ruleStatus; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleStatus"


    // $ANTLR start "ruleStatus"
    // InternalMyDsl.g:1999:1: ruleStatus returns [EObject current=null] : ( ( (lv_isCurrent_0_0= 'current' ) ) | ( (lv_isDeprecated_1_0= 'deprecated' ) ) | ( (lv_isObsolete_2_0= 'obsolete' ) ) ) ;
    public final EObject ruleStatus() throws RecognitionException {
        EObject current = null;

        Token lv_isCurrent_0_0=null;
        Token lv_isDeprecated_1_0=null;
        Token lv_isObsolete_2_0=null;


        	enterRule();

        try {
            // InternalMyDsl.g:2005:2: ( ( ( (lv_isCurrent_0_0= 'current' ) ) | ( (lv_isDeprecated_1_0= 'deprecated' ) ) | ( (lv_isObsolete_2_0= 'obsolete' ) ) ) )
            // InternalMyDsl.g:2006:2: ( ( (lv_isCurrent_0_0= 'current' ) ) | ( (lv_isDeprecated_1_0= 'deprecated' ) ) | ( (lv_isObsolete_2_0= 'obsolete' ) ) )
            {
            // InternalMyDsl.g:2006:2: ( ( (lv_isCurrent_0_0= 'current' ) ) | ( (lv_isDeprecated_1_0= 'deprecated' ) ) | ( (lv_isObsolete_2_0= 'obsolete' ) ) )
            int alt19=3;
            switch ( input.LA(1) ) {
            case 55:
                {
                alt19=1;
                }
                break;
            case 56:
                {
                alt19=2;
                }
                break;
            case 57:
                {
                alt19=3;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 19, 0, input);

                throw nvae;
            }

            switch (alt19) {
                case 1 :
                    // InternalMyDsl.g:2007:3: ( (lv_isCurrent_0_0= 'current' ) )
                    {
                    // InternalMyDsl.g:2007:3: ( (lv_isCurrent_0_0= 'current' ) )
                    // InternalMyDsl.g:2008:4: (lv_isCurrent_0_0= 'current' )
                    {
                    // InternalMyDsl.g:2008:4: (lv_isCurrent_0_0= 'current' )
                    // InternalMyDsl.g:2009:5: lv_isCurrent_0_0= 'current'
                    {
                    lv_isCurrent_0_0=(Token)match(input,55,FOLLOW_2); 

                    					newLeafNode(lv_isCurrent_0_0, grammarAccess.getStatusAccess().getIsCurrentCurrentKeyword_0_0());
                    				

                    					if (current==null) {
                    						current = createModelElement(grammarAccess.getStatusRule());
                    					}
                    					setWithLastConsumed(current, "isCurrent", lv_isCurrent_0_0 != null, "current");
                    				

                    }


                    }


                    }
                    break;
                case 2 :
                    // InternalMyDsl.g:2022:3: ( (lv_isDeprecated_1_0= 'deprecated' ) )
                    {
                    // InternalMyDsl.g:2022:3: ( (lv_isDeprecated_1_0= 'deprecated' ) )
                    // InternalMyDsl.g:2023:4: (lv_isDeprecated_1_0= 'deprecated' )
                    {
                    // InternalMyDsl.g:2023:4: (lv_isDeprecated_1_0= 'deprecated' )
                    // InternalMyDsl.g:2024:5: lv_isDeprecated_1_0= 'deprecated'
                    {
                    lv_isDeprecated_1_0=(Token)match(input,56,FOLLOW_2); 

                    					newLeafNode(lv_isDeprecated_1_0, grammarAccess.getStatusAccess().getIsDeprecatedDeprecatedKeyword_1_0());
                    				

                    					if (current==null) {
                    						current = createModelElement(grammarAccess.getStatusRule());
                    					}
                    					setWithLastConsumed(current, "isDeprecated", lv_isDeprecated_1_0 != null, "deprecated");
                    				

                    }


                    }


                    }
                    break;
                case 3 :
                    // InternalMyDsl.g:2037:3: ( (lv_isObsolete_2_0= 'obsolete' ) )
                    {
                    // InternalMyDsl.g:2037:3: ( (lv_isObsolete_2_0= 'obsolete' ) )
                    // InternalMyDsl.g:2038:4: (lv_isObsolete_2_0= 'obsolete' )
                    {
                    // InternalMyDsl.g:2038:4: (lv_isObsolete_2_0= 'obsolete' )
                    // InternalMyDsl.g:2039:5: lv_isObsolete_2_0= 'obsolete'
                    {
                    lv_isObsolete_2_0=(Token)match(input,57,FOLLOW_2); 

                    					newLeafNode(lv_isObsolete_2_0, grammarAccess.getStatusAccess().getIsObsoleteObsoleteKeyword_2_0());
                    				

                    					if (current==null) {
                    						current = createModelElement(grammarAccess.getStatusRule());
                    					}
                    					setWithLastConsumed(current, "isObsolete", lv_isObsolete_2_0 != null, "obsolete");
                    				

                    }


                    }


                    }
                    break;

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleStatus"

    // Delegated rules


 

    public static final BitSet FOLLOW_1 = new BitSet(new long[]{0x0000000000000000L});
    public static final BitSet FOLLOW_2 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_3 = new BitSet(new long[]{0x0000000000000012L});
    public static final BitSet FOLLOW_4 = new BitSet(new long[]{0x0000000000002000L});
    public static final BitSet FOLLOW_5 = new BitSet(new long[]{0x0000000000084000L});
    public static final BitSet FOLLOW_6 = new BitSet(new long[]{0x0000000000008000L});
    public static final BitSet FOLLOW_7 = new BitSet(new long[]{0x0000000000010000L});
    public static final BitSet FOLLOW_8 = new BitSet(new long[]{0x0000000000020000L});
    public static final BitSet FOLLOW_9 = new BitSet(new long[]{0x0000000000040010L});
    public static final BitSet FOLLOW_10 = new BitSet(new long[]{0x0000000000000010L});
    public static final BitSet FOLLOW_11 = new BitSet(new long[]{0x0000000000300000L});
    public static final BitSet FOLLOW_12 = new BitSet(new long[]{0x00000017FAC00010L});
    public static final BitSet FOLLOW_13 = new BitSet(new long[]{0x0000000001000000L});
    public static final BitSet FOLLOW_14 = new BitSet(new long[]{0x0000000004000000L});
    public static final BitSet FOLLOW_15 = new BitSet(new long[]{0x0000000000104000L});
    public static final BitSet FOLLOW_16 = new BitSet(new long[]{0x0000000800000000L});
    public static final BitSet FOLLOW_17 = new BitSet(new long[]{0x0000000000002020L});
    public static final BitSet FOLLOW_18 = new BitSet(new long[]{0x0000000000000030L});
    public static final BitSet FOLLOW_19 = new BitSet(new long[]{0x0000000000004030L});
    public static final BitSet FOLLOW_20 = new BitSet(new long[]{0x0000002000000000L});
    public static final BitSet FOLLOW_21 = new BitSet(new long[]{0x0000004000000000L});
    public static final BitSet FOLLOW_22 = new BitSet(new long[]{0x0000000000000040L});
    public static final BitSet FOLLOW_23 = new BitSet(new long[]{0x0000008000000000L});
    public static final BitSet FOLLOW_24 = new BitSet(new long[]{0x0000010000000000L});
    public static final BitSet FOLLOW_25 = new BitSet(new long[]{0x0000020000000000L});
    public static final BitSet FOLLOW_26 = new BitSet(new long[]{0x0002000000010000L});
    public static final BitSet FOLLOW_27 = new BitSet(new long[]{0x0000040000000000L});
    public static final BitSet FOLLOW_28 = new BitSet(new long[]{0x0000380000000000L});
    public static final BitSet FOLLOW_29 = new BitSet(new long[]{0x0000300000000000L});
    public static final BitSet FOLLOW_30 = new BitSet(new long[]{0x0000200000000000L});
    public static final BitSet FOLLOW_31 = new BitSet(new long[]{0x007C000000000000L});
    public static final BitSet FOLLOW_32 = new BitSet(new long[]{0x0000400000000000L});
    public static final BitSet FOLLOW_33 = new BitSet(new long[]{0x0380000000000000L});
    public static final BitSet FOLLOW_34 = new BitSet(new long[]{0x0000800000010000L});
    public static final BitSet FOLLOW_35 = new BitSet(new long[]{0x0000000002000000L});
    public static final BitSet FOLLOW_36 = new BitSet(new long[]{0x0001000000000000L});

}