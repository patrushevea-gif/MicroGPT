import {describe,it,expect} from 'vitest';import {encryptMessage,decryptMessage} from '../crypto/e2ee';
describe('e2ee',()=>{it('encrypt/decrypt',async()=>{const key=await crypto.subtle.generateKey({name:'AES-GCM',length:256},true,['encrypt','decrypt']);const e=await encryptMessage(key,'hello',1);const d=await decryptMessage(key,e.iv,e.ciphertext);expect(d).toBe('hello');});});
