import { Injectable } from '@angular/core';
import serverurl from './serverurl';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
@Injectable({
  providedIn: 'root'
})
export class WorkingqualificationService {

  constructor(private http:HttpClient) { }

   getalluser():Observable<WorkingqualificationService[]>
  {
    return this.http.get<WorkingqualificationService[]>(serverurl+"/workingqualification")
  }
  addem(ad:WorkingqualificationService):Observable<WorkingqualificationService>
  {
    return this.http.post<WorkingqualificationService>(serverurl+"/workingqualification",ad)
  }
  del(id:any):Observable<any>
  {
    return this.http.delete(serverurl+"/workingqualification/"+id)
  }
  update(id:any,ad:WorkingqualificationService):Observable<WorkingqualificationService>
  {
    return this.http.put<WorkingqualificationService>(serverurl+"/workingqualification/"+id,ad)
  }
  search(id:any):Observable<WorkingqualificationService>
  {
    return this.http.get<WorkingqualificationService>(serverurl+"/workingqualification/"+id)
  }
 
}
